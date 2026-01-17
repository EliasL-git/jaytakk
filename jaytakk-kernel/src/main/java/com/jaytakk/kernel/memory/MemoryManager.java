package com.jaytakk.kernel.memory;

import java.util.*;

/**
 * Manages memory allocation and deallocation
 */
public class MemoryManager {

    private static final int PAGE_SIZE = 4096; // 4KB pages
    private long totalMemory;
    private long usedMemory;
    private Map<Long, MemoryBlock> allocatedBlocks;
    private LinkedList<MemoryBlock> freeBlocks;

    public void initialize() {
        this.totalMemory = Runtime.getRuntime().totalMemory();
        this.usedMemory = 0;
        this.allocatedBlocks = new HashMap<>();
        this.freeBlocks = new LinkedList<>();
        
        // Initialize with one large free block
        freeBlocks.add(new MemoryBlock(0, totalMemory - usedMemory));
        
        System.out.println("  Memory Manager initialized: " + (totalMemory / (1024 * 1024)) + " MB total");
    }

    public synchronized long allocate(long size) {
        // Align to page size
        long alignedSize = ((size + PAGE_SIZE - 1) / PAGE_SIZE) * PAGE_SIZE;
        
        for (MemoryBlock block : freeBlocks) {
            if (block.size >= alignedSize) {
                long address = block.address;
                allocatedBlocks.put(address, new MemoryBlock(address, alignedSize));
                
                if (block.size == alignedSize) {
                    freeBlocks.remove(block);
                } else {
                    block.address += alignedSize;
                    block.size -= alignedSize;
                }
                
                usedMemory += alignedSize;
                return address;
            }
        }
        
        throw new OutOfMemoryError("Failed to allocate " + alignedSize + " bytes");
    }

    public synchronized void free(long address) {
        MemoryBlock block = allocatedBlocks.remove(address);
        if (block != null) {
            freeBlocks.add(block);
            usedMemory -= block.size;
            coalesceBlocks();
        }
    }

    private void coalesceBlocks() {
        // Simple coalescing of adjacent free blocks
        freeBlocks.sort((a, b) -> Long.compare(a.address, b.address));
    }

    public long getMemoryUsage() {
        return usedMemory;
    }

    public long getTotalMemory() {
        return totalMemory;
    }

    public double getMemoryUtilization() {
        return (double) usedMemory / totalMemory * 100;
    }

    private static class MemoryBlock {
        long address;
        long size;

        MemoryBlock(long address, long size) {
            this.address = address;
            this.size = size;
        }
    }
}
