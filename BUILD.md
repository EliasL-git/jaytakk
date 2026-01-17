# JayTakk OS - Complete Build Guide

## Prerequisites

1. **Java Development Kit (JDK) 17+**
   ```bash
   java -version
   ```

2. **Apache Maven 3.6+**
   ```bash
   mvn -version
   ```

3. **For ISO creation on Linux/macOS**
   ```bash
   # Install mkisofs
   # Ubuntu/Debian:
   sudo apt-get install mkisofs
   
   # macOS (Homebrew):
   brew install cdrtools
   ```

4. **For testing ISO (optional)**
   ```bash
   # Install QEMU
   # Ubuntu/Debian:
   sudo apt-get install qemu-system-x86
   
   # macOS (Homebrew):
   brew install qemu
   ```

## Build Steps

### Step 1: Clean and Package

```bash
cd /path/to/Jaytakk
mvn clean package
```

This will:
- Compile all Java source code
- Create the bootable kernel JAR
- Generate ISO source structure
- Run build instructions

### Step 2: Verify Build Output

Check for successful build messages:
```
[INFO] Building JayTakk Kernel
[INFO] Building ISO structure
[INFO] ISO build directory created at target/iso-build
```

### Step 3: Create ISO Image

#### Option A: Linux/macOS with mkisofs

```bash
cd jaytakk-iso/target
mkisofs -R -o jaytakk.iso iso-build/
```

Verify ISO creation:
```bash
ls -lh jaytakk.iso
file jaytakk.iso
```

#### Option B: Windows with ISO Tool

1. Download ImgBurn, PowerISO, or ISO Workshop
2. Open the tool
3. Create new ISO project
4. Add files from: `jaytakk-iso\target\iso-build\`
5. Save as `jaytakk.iso`

#### Option C: Cross-platform with xorriso

```bash
cd jaytakk-iso/target
xorriso -as mkisofs -R -o jaytakk.iso iso-build/
```

### Step 4: Test the ISO

#### Using QEMU (Linux/macOS)

```bash
qemu-system-x86_64 -cdrom jaytakk.iso -boot d -m 512M
```

#### Using QEMU (Windows)

```bash
qemu-system-x86_64.exe -cdrom jaytakk.iso -boot d -m 512M
```

#### Using Virtual Machine Software

1. **VirtualBox**
   - Create new VM
   - Attach ISO as boot CD
   - Start VM

2. **VMware**
   - Create new VM
   - Set boot device to CD
   - Attach ISO
   - Start VM

3. **Hyper-V** (Windows)
   - Create new Gen1 VM
   - Configure to boot from ISO
   - Start VM

## Build Directory Structure

After building, you'll have:

```
Jaytakk/
├── jaytakk-kernel/
│   ├── src/main/java/com/jaytakk/kernel/
│   ├── pom.xml
│   └── target/
│       ├── jaytakk-kernel-boot.jar
│       └── jaytakk-kernel.jar
│
├── jaytakk-iso/
│   ├── src/main/java/com/jaytakk/iso/
│   ├── pom.xml
│   └── target/
│       ├── jaytakk-iso-builder.jar
│       ├── iso-build/
│       │   ├── boot/
│       │   │   ├── grub/
│       │   │   │   └── grub.cfg
│       │   │   └── java/
│       │   │       └── kernel.jar
│       │   └── VERSION
│       └── jaytakk.iso (after mkisofs)
│
├── pom.xml (parent POM)
├── README.md
└── BUILD.md (this file)
```

## Troubleshooting

### Maven Build Fails

**Issue**: `[ERROR] COMPILATION ERROR`
- Solution: Verify Java 17+ is installed and set as default

**Issue**: `[ERROR] skipping a required package`
- Solution: Check Maven is properly installed and in PATH

### ISO Creation Fails

**Issue**: `mkisofs: command not found`
- Solution: Install cdrtools/mkisofs package for your OS

**Issue**: `Permission denied` (Linux/macOS)
- Solution: Ensure write permissions in target directory

### ISO Won't Boot

**Issue**: `No bootable device found`
- Solution: Use `-boot d` flag in QEMU to force CD boot
- Verify ISO was created successfully with `file jaytakk.iso`

**Issue**: `Java not found` when running kernel
- Solution: Ensure JRE is available in VM environment

## Advanced Build Options

### Build with Custom JVM Options

```bash
mvn clean package -Dorg.slf4j.simpleLogger.defaultLogLevel=debug
```

### Skip Tests

```bash
mvn clean package -DskipTests
```

### Build Specific Module

```bash
mvn clean package -pl jaytakk-kernel
```

### Full Rebuild with Cleanup

```bash
mvn clean
rm -rf jaytakk-iso/target/iso-build
mvn package
```

## Verification Commands

Check compilation:
```bash
mvn compile -X
```

Check JAR integrity:
```bash
jar tf jaytakk-kernel/target/jaytakk-kernel-boot.jar
```

Check ISO contents:
```bash
iso-info -f jaytakk.iso
# or
isoinfo -l -i jaytakk.iso
```

## Distribution

To distribute JayTakk OS:

1. Create release package:
   ```bash
   tar czf jaytakk-0.1.0-release.tar.gz \
       jaytakk-iso/target/jaytakk.iso \
       README.md BUILD.md
   ```

2. Include boot instructions
3. Provide QEMU command examples
4. List system requirements

## Next Steps

After successful build:

1. **Run the kernel**: `java -jar jaytakk-kernel/target/jaytakk-kernel-boot.jar`
2. **Test commands**: Try `help`, `ps`, `memory`, `echo hello`
3. **Boot from ISO**: Test in QEMU or VM
4. **Extend features**: Add new kernel features and rebuild

## Support

For build issues:
- Check all prerequisites are installed
- Verify paths and permissions
- Run `mvn clean package` from project root
- Check Maven output for specific error messages
