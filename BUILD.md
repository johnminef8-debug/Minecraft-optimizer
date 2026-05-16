# Building MinecraftOptimizer

## Prerequisites

### 1. Install Java Development Kit (JDK)

**Windows/Mac/Linux:**
```bash
# Check if Java is installed
java -version

# Should show Java 11 or higher
# If not, download from https://adoptium.net/
```

### 2. Install Maven

**Windows:**
- Download from https://maven.apache.org/download.cgi
- Extract to `C:\Program Files\Apache\maven`
- Add `C:\Program Files\Apache\maven\bin` to PATH

**Mac (Homebrew):**
```bash
brew install maven
```

**Linux (Ubuntu/Debian):**
```bash
sudo apt-get install maven
```

**Verify:**
```bash
mvn -version
```

## Building the JAR

### Step 1: Clone the Repository

```bash
git clone https://github.com/johnminef8-debug/minecraft-optimizer.git
cd minecraft-optimizer
```

### Step 2: Build with Maven

```bash
mvn clean package
```

### Step 3: Locate the JAR

The compiled JAR will be at:
```
target/minecraft-optimizer-1.0.0.jar
```

## Installation on Server

### Step 1: Copy JAR to Server

```bash
# On your local machine
cp target/minecraft-optimizer-1.0.0.jar /path/to/server/plugins/
```

Or manually copy the file from `target/` to your server's `plugins/` folder.

### Step 2: Restart Server

```bash
# SSH into your server and restart
sudo systemctl restart minecraft-server

# Or restart manually in server console
stop
# Wait 10 seconds
# Start server again
```

### Step 3: Verify Installation

```bash
# In server console, you should see:
# [MinecraftOptimizer] MinecraftOptimizer v1.0.0 Enabled
# [ChunkOptimizer] Started...
# [EntityOptimizer] Started...
# [TickOptimizer] Started...
# [MemoryOptimizer] Started...
```

## Testing the Installation

### Run Commands

```bash
# In Minecraft server console or as admin player:
/optim stats

# Expected output:
# ========== MinecraftOptimizer Stats ==========
# 📊 Chunk Stats: X chunks unloaded
# 📊 Entity Stats: Y entities removed
# 📊 Tick Stats: Z TPS
# etc...
```

## Troubleshooting

### Build fails: "Could not find goal 'clean'"

**Solution:** Maven not installed or not in PATH
```bash
# Verify Maven installation
mvn -version

# If not found, add to PATH or use full path:
/path/to/maven/bin/mvn clean package
```

### Build fails: "Java version not compatible"

**Solution:** Java version too old
```bash
# Check Java version
java -version

# Need Java 11+
# Download from: https://adoptium.net/

# After installing, verify:
java -version  # Should show Java 11 or higher
```

### Build fails: "Cannot resolve symbol"

**Solution:** Maven dependencies not downloading
```bash
# Clear Maven cache and rebuild
rm -rf ~/.m2/repository
mvn clean package
```

### Plugin doesn't load on server

**Solution:** Check console logs
```bash
# Server console should show:
# [MinecraftOptimizer] MinecraftOptimizer v1.0.0 Enabled

# If error appears:
# Check that Bukkit/Paper version matches pom.xml
# Update pom.xml to match your server version
```

## Advanced Building

### Build with Specific Configuration

```bash
# Skip tests (faster)
mvn clean package -DskipTests

# Verbose output
mvn clean package -X

# Update dependencies
mvn clean package -U
```

### Custom Build Output

```bash
# Rename JAR during build
mvn clean package -Dbuild.finalName=minecraft-optimizer-custom

# Result: target/minecraft-optimizer-custom.jar
```

## Build Output Details

After running `mvn clean package`, you'll see:

```
[INFO] BUILD SUCCESS
[INFO] Total time: X.XXX s
[INFO] Finished at: YYYY-MM-DD'T'HH:MM:SS±HHMM
[INFO] Final Memory: XXm/XXXm
```

The JAR file is now ready to deploy!

## Support

If you encounter build issues:
1. Check that Java version is 11+
2. Verify Maven is installed
3. Clear Maven cache: `rm -rf ~/.m2/repository`
4. Try building again: `mvn clean package`
5. Check GitHub issues for common problems