package com.jaytakk.kernel.filesystem;

import java.util.*;

/**
 * Virtual File System
 */
public class FileSystem {

    private VirtualDirectory rootDirectory;
    private Map<String, VirtualFile> fileTable;
    private long nextInodeId = 1;

    public void initialize() {
        this.fileTable = new HashMap<>();
        this.rootDirectory = new VirtualDirectory("/", nextInodeId++);
        
        // Create basic system directories
        rootDirectory.addDirectory(new VirtualDirectory("/bin", nextInodeId++));
        rootDirectory.addDirectory(new VirtualDirectory("/etc", nextInodeId++));
        rootDirectory.addDirectory(new VirtualDirectory("/home", nextInodeId++));
        rootDirectory.addDirectory(new VirtualDirectory("/var", nextInodeId++));
        rootDirectory.addDirectory(new VirtualDirectory("/tmp", nextInodeId++));
        
        System.out.println("  File System initialized");
    }

    public void createFile(String path) {
        VirtualFile file = new VirtualFile(path, nextInodeId++);
        fileTable.put(path, file);
    }

    public VirtualFile getFile(String path) {
        return fileTable.get(path);
    }

    public VirtualDirectory getRootDirectory() {
        return rootDirectory;
    }

    public void listDirectory(String path) {
        if (path.equals("/")) {
            rootDirectory.list();
        }
    }

    public static class VirtualFile {
        private String name;
        private long inodeId;
        private long size;
        private long createdAt;
        private long modifiedAt;
        private byte[] content;

        public VirtualFile(String name, long inodeId) {
            this.name = name;
            this.inodeId = inodeId;
            this.size = 0;
            this.createdAt = System.currentTimeMillis();
            this.modifiedAt = this.createdAt;
            this.content = new byte[0];
        }

        public void write(byte[] data) {
            this.content = data;
            this.size = data.length;
            this.modifiedAt = System.currentTimeMillis();
        }

        public byte[] read() {
            return content;
        }

        public String getName() { return name; }
        public long getSize() { return size; }
        public long getInodeId() { return inodeId; }
    }

    public static class VirtualDirectory {
        private String name;
        private long inodeId;
        private Map<String, VirtualFile> files;
        private Map<String, VirtualDirectory> directories;

        public VirtualDirectory(String name, long inodeId) {
            this.name = name;
            this.inodeId = inodeId;
            this.files = new HashMap<>();
            this.directories = new HashMap<>();
        }

        public void addFile(VirtualFile file) {
            files.put(file.name, file);
        }

        public void addDirectory(VirtualDirectory dir) {
            directories.put(dir.name, dir);
        }

        public void list() {
            System.out.println("Directory listing for " + name);
            directories.forEach((n, d) -> System.out.println("  [DIR] " + n));
            files.forEach((n, f) -> System.out.println("  [FILE] " + n + " (" + f.size + " bytes)"));
        }

        public String getName() { return name; }
    }
}
