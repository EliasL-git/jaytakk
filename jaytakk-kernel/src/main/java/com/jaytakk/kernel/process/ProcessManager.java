package com.jaytakk.kernel.process;

import java.util.*;
import java.util.concurrent.*;

/**
 * Manages processes and scheduling
 */
public class ProcessManager {

    private static final int MAX_PROCESSES = 1024;
    private int nextPID = 1;
    private Map<Integer, Process> processes;
    private ExecutorService scheduler;
    private Queue<Integer> readyQueue;

    public void initialize() {
        this.processes = new ConcurrentHashMap<>();
        this.scheduler = Executors.newFixedThreadPool(
            Runtime.getRuntime().availableProcessors()
        );
        this.readyQueue = new ConcurrentLinkedQueue<>();
        
        System.out.println("  Process Manager initialized (max " + MAX_PROCESSES + " processes)");
    }

    public synchronized int createProcess(String name, Runnable task) {
        if (processes.size() >= MAX_PROCESSES) {
            throw new RuntimeException("Process limit reached");
        }
        
        int pid = nextPID++;
        Process process = new Process(pid, name, task);
        processes.put(pid, process);
        readyQueue.offer(pid);
        
        return pid;
    }

    public void startProcess(int pid) {
        Process process = processes.get(pid);
        if (process != null && process.getState() == ProcessState.CREATED) {
            process.setState(ProcessState.READY);
            scheduler.execute(process::run);
        }
    }

    public void terminateProcess(int pid) {
        Process process = processes.remove(pid);
        if (process != null) {
            process.setState(ProcessState.TERMINATED);
        }
    }

    public Process getProcess(int pid) {
        return processes.get(pid);
    }

    public void listProcesses() {
        System.out.println("\nActive Processes:");
        System.out.println("PID  | NAME");
        System.out.println("-----|---------------------");
        processes.forEach((pid, process) -> {
            System.out.printf("%-4d | %s [%s]\n", pid, process.getName(), process.getState());
        });
        System.out.println();
    }

    public void shutdown() {
        scheduler.shutdown();
    }

    public static class Process implements Runnable {
        private int pid;
        private String name;
        private Runnable task;
        private ProcessState state;
        private long createdAt;
        private long startedAt;

        public Process(int pid, String name, Runnable task) {
            this.pid = pid;
            this.name = name;
            this.task = task;
            this.state = ProcessState.CREATED;
            this.createdAt = System.currentTimeMillis();
        }

        @Override
        public void run() {
            try {
                state = ProcessState.RUNNING;
                startedAt = System.currentTimeMillis();
                task.run();
                state = ProcessState.COMPLETED;
            } catch (Exception e) {
                state = ProcessState.FAILED;
                System.err.println("[PROCESS] PID " + pid + " crashed: " + e.getMessage());
            }
        }

        public int getPID() { return pid; }
        public String getName() { return name; }
        public ProcessState getState() { return state; }
        public void setState(ProcessState state) { this.state = state; }
    }

    public enum ProcessState {
        CREATED, READY, RUNNING, WAITING, COMPLETED, FAILED, TERMINATED
    }
}
