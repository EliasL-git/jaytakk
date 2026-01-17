package com.jaytakk.kernel;

import com.jaytakk.kernel.boot.Bootloader;
import com.jaytakk.kernel.memory.MemoryManager;
import com.jaytakk.kernel.process.ProcessManager;
import com.jaytakk.kernel.filesystem.FileSystem;

/**
 * JayTakk OS Kernel - Main entry point
 * Initializes core subsystems and starts the OS
 */
public class JayTakkKernel {

    private static final String VERSION = "0.1.0";
    private static MemoryManager memoryManager;
    private static ProcessManager processManager;
    private static FileSystem fileSystem;

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║     JayTakk Operating System       ║");
        System.out.println("║         Version " + VERSION + "             ║");
        System.out.println("╚════════════════════════════════════╝");
        System.out.println();

        try {
            // Initialize bootloader
            System.out.println("[BOOT] Initializing bootloader...");
            Bootloader.initialize();

            // Initialize memory management
            System.out.println("[INIT] Initializing memory manager...");
            memoryManager = new MemoryManager();
            memoryManager.initialize();

            // Initialize file system
            System.out.println("[INIT] Initializing file system...");
            fileSystem = new FileSystem();
            fileSystem.initialize();

            // Initialize process manager
            System.out.println("[INIT] Initializing process manager...");
            processManager = new ProcessManager();
            processManager.initialize();

            // Start shell
            System.out.println("[BOOT] Boot complete. Starting shell...");
            System.out.println();
            
            JayTakkShell shell = new JayTakkShell(fileSystem, processManager);
            shell.start();

        } catch (Exception e) {
            System.err.println("[PANIC] Kernel initialization failed!");
            e.printStackTrace();
            System.exit(1);
        }
    }

    public static MemoryManager getMemoryManager() {
        return memoryManager;
    }

    public static ProcessManager getProcessManager() {
        return processManager;
    }

    public static FileSystem getFileSystem() {
        return fileSystem;
    }
}
