package com.jaytakk.kernel;

import com.jaytakk.kernel.filesystem.FileSystem;
import com.jaytakk.kernel.process.ProcessManager;
import java.util.Scanner;

/**
 * Interactive command shell for JayTakk OS
 */
public class JayTakkShell {

    private FileSystem fileSystem;
    private ProcessManager processManager;
    private String currentDirectory = "/";
    private boolean running = true;

    public JayTakkShell(FileSystem fileSystem, ProcessManager processManager) {
        this.fileSystem = fileSystem;
        this.processManager = processManager;
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);
        
        while (running) {
            System.out.print("jaytakk> ");
            String input = scanner.nextLine().trim();
            
            if (input.isEmpty()) {
                continue;
            }
            
            processCommand(input);
        }
        
        scanner.close();
    }

    private void processCommand(String input) {
        String[] parts = input.split("\\s+");
        String command = parts[0];
        
        switch (command) {
            case "help":
                printHelp();
                break;
            case "ls":
                fileSystem.listDirectory(currentDirectory);
                break;
            case "ps":
                processManager.listProcesses();
                break;
            case "echo":
                echo(parts);
                break;
            case "memory":
                printMemoryStats();
                break;
            case "clear":
                clearScreen();
                break;
            case "exit":
                running = false;
                System.out.println("Shutting down JayTakk OS...");
                break;
            default:
                System.out.println("Unknown command: " + command);
        }
    }

    private void echo(String[] parts) {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i < parts.length; i++) {
            sb.append(parts[i]).append(" ");
        }
        System.out.println(sb.toString().trim());
    }

    private void printMemoryStats() {
        JayTakkKernel kernel = JayTakkKernel.class.getEnclosingClass() != null 
            ? JayTakkKernel.class : JayTakkKernel.class;
        System.out.println("\nMemory Statistics:");
        System.out.println("  Total Memory: " + Runtime.getRuntime().totalMemory() / (1024 * 1024) + " MB");
        System.out.println("  Free Memory: " + Runtime.getRuntime().freeMemory() / (1024 * 1024) + " MB");
        System.out.println("  Used Memory: " + (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / (1024 * 1024) + " MB");
    }

    private void clearScreen() {
        System.out.print("\033[2J\033[H");
        System.out.flush();
    }

    private void printHelp() {
        System.out.println("\nJayTakk OS - Built-in Commands:");
        System.out.println("  help       - Show this help message");
        System.out.println("  ls         - List directory contents");
        System.out.println("  ps         - List active processes");
        System.out.println("  echo TEXT  - Print text");
        System.out.println("  memory     - Show memory statistics");
        System.out.println("  clear      - Clear screen");
        System.out.println("  exit       - Shutdown OS");
        System.out.println();
    }
}
