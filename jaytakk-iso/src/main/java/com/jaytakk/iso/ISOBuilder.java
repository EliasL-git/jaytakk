package com.jaytakk.iso;

import java.io.*;
import java.nio.file.*;
import java.util.*;

/**
 * Builds JayTakk OS ISO image
 */
public class ISOBuilder {

    public static void main(String[] args) throws IOException {
        System.out.println("JayTakk OS ISO Builder v0.1.0");
        System.out.println("================================\n");

        String isoDir = args.length > 0 ? args[0] : "iso-build";
        String outputFile = args.length > 1 ? args[1] : "jaytakk.iso";

        buildISO(isoDir, outputFile);
    }

    public static void buildISO(String isoSourceDir, String outputFile) throws IOException {
        Path sourcePath = Paths.get(isoSourceDir);

        if (!Files.exists(sourcePath)) {
            System.err.println("Error: ISO source directory not found: " + isoSourceDir);
            System.exit(1);
        }

        System.out.println("Source directory: " + sourcePath.toAbsolutePath());
        System.out.println("Output ISO file: " + outputFile);
        System.out.println("\nISO Contents:");

        // List all files to be included
        Files.walk(sourcePath)
             .filter(Files::isRegularFile)
             .forEach(file -> {
                 String relativePath = sourcePath.relativize(file).toString();
                 long size = 0;
                 try {
                     size = Files.size(file);
                 } catch (IOException e) {
                     e.printStackTrace();
                 }
                 System.out.printf("  %-50s %8d bytes\n", relativePath, size);
             });

        System.out.println("\n[INFO] To create the actual ISO image:");
        System.out.println("  On Linux: mkisofs -R -o " + outputFile + " " + isoSourceDir);
        System.out.println("  On macOS: mkisofs -R -o " + outputFile + " " + isoSourceDir);
        System.out.println("  On Windows: Use ImgBurn or similar ISO authoring tool");
        System.out.println("\n[INFO] To test the ISO with QEMU:");
        System.out.println("  qemu-system-x86_64 -cdrom " + outputFile + " -boot d");
    }
}
