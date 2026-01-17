# JayTakk OS - A Java-based Operating System

A complete Java-based operating system with bootloader, kernel, memory management, file system, and process scheduling - compilable into an ISO image.

## Features

- **Java-based Kernel**: Entire OS core written in Java
- **Memory Management**: Paging and memory allocation
- **File System**: Virtual file system with directory structure
- **Process Management**: Process creation, scheduling, and lifecycle management
- **Interactive Shell**: Command-line interface for OS interaction
- **ISO Bootable**: Compiles to an ISO image for virtualization

## Architecture

```
jaytakk-kernel/
├── boot/          # Bootloader initialization
├── memory/        # Memory management
├── filesystem/    # Virtual file system
├── process/       # Process management
└── JayTakkShell   # Interactive shell

jaytakk-iso/
└── ISO builder and packaging
```

## Quick Start

### Build the Project

```bash
mvn clean package
```

### Run JayTakk OS (Direct Java)

```bash
java -jar jaytakk-kernel/target/jaytakk-kernel-boot.jar
```

### Commands in JayTakk Shell

```
help              - Show available commands
ls                - List directory contents
ps                - List active processes
echo TEXT         - Print text
memory            - Show memory statistics
clear             - Clear screen
exit              - Shutdown OS
```

## Building ISO Image

After building with Maven, the ISO source structure is created in:
```
target/iso-build/
├── boot/
│   ├── grub/
│   │   └── grub.cfg
│   └── java/
│       └── kernel.jar
└── VERSION
```

### Create ISO on Linux/macOS:
```bash
cd jaytakk-iso/target
mkisofs -R -o jaytakk.iso iso-build/
```

### Test with QEMU:
```bash
qemu-system-x86_64 -cdrom jaytakk.iso -boot d
```

### Create ISO on Windows:
Use an ISO authoring tool like:
- ImgBurn
- ISO Workshop
- PowerISO

Point them to the `target/iso-build/` directory contents.

## System Requirements

- **Minimum RAM**: 64 MB (for virtual environment)
- **Java**: JDK 17 or higher
- **Maven**: 3.6 or higher

## Modules

### jaytakk-kernel
Core OS kernel with all subsystems.

**Key Classes:**
- `JayTakkKernel` - Main entry point
- `Bootloader` - Boot initialization
- `MemoryManager` - Virtual memory management
- `FileSystem` - Virtual file system
- `ProcessManager` - Process scheduler

### jaytakk-iso
ISO image builder and packaging.

**Key Classes:**
- `ISOBuilder` - Creates bootable ISO structure

## Boot Sequence

1. **Bootloader Phase**: System verification and initialization
2. **Memory Init**: Memory manager startup
3. **File System Init**: VFS setup with basic directories
4. **Process Manager Init**: Scheduler and process table initialization
5. **Shell Start**: Interactive command prompt

## Example Session

```
╔════════════════════════════════════╗
║     JayTakk Operating System       ║
║         Version 0.1.0              ║
╚════════════════════════════════════╝

[BOOT] Initializing bootloader...
[BOOTLOADER] Verifying system requirements...
  Java Version: 17.0.x
  Max Memory: 512 MB
  CPU Cores: 8
[BOOTLOADER] Loading boot parameters...
[BOOTLOADER] Setting up I/O subsystems...
[BOOTLOADER] Ready to hand off control to kernel
[INIT] Initializing memory manager...
  Memory Manager initialized: 512 MB total
[INIT] Initializing file system...
  File System initialized
[INIT] Initializing process manager...
  Process Manager initialized (max 1024 processes)
[BOOT] Boot complete. Starting shell...

jaytakk> help

JayTakk OS - Built-in Commands:
  help       - Show this help message
  ls         - List directory contents
  ps         - List active processes
  echo TEXT  - Print text
  memory     - Show memory statistics
  clear      - Clear screen
  exit       - Shutdown OS

jaytakk> memory

Memory Statistics:
  Total Memory: 512 MB
  Free Memory: 498 MB
  Used Memory: 14 MB

jaytakk>
```

## Extending JayTakk

### Add a New System Call
1. Create interface in kernel package
2. Implement in appropriate manager class
3. Register in shell command handler

### Add Device Support
1. Create device driver in new `devices/` package
2. Register with kernel initialization
3. Add commands to shell

## Future Enhancements

- Device drivers (disk, network)
- User privilege levels
- Inter-process communication (IPC)
- Networking stack
- Graphics subsystem
- Module/driver loading system

## License

Open Source - JayTakk OS Project
