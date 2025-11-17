# Maven Setup Complete! ✅

## What Was Done

1. **Maven 3.9.5 Installed**
   - Location: `C:\Users\radha\apache-maven`
   - Executable: `C:\Users\radha\apache-maven\bin\mvn.cmd`

2. **Project Compiled Successfully**
   - All Java files compiled without errors
   - Dependencies resolved correctly

3. **Helper Scripts Created**
   - `run.bat` - Easy way to run Maven commands
   - `setup_maven.ps1` - Maven installation script (already executed)

## How to Use Maven

### Option 1: Use Full Path (Current Session)
```bash
C:\Users\radha\apache-maven\bin\mvn.cmd <command>
```

### Option 2: Use Helper Script
```bash
run.bat <maven-command>
```

Examples:
```bash
run.bat clean compile
run.bat spring-boot:run
run.bat clean package
```

### Option 3: Add to PATH Permanently (Recommended)

To use `mvn` command directly in any terminal:

1. **Windows Settings Method:**
   - Press `Win + X` and select "System"
   - Click "Advanced system settings"
   - Click "Environment Variables"
   - Under "User variables", find "Path" and click "Edit"
   - Click "New" and add: `C:\Users\radha\apache-maven\bin`
   - Click "OK" on all dialogs
   - Restart your terminal

2. **PowerShell Method (Current Session Only):**
   ```powershell
   $env:PATH += ";C:\Users\radha\apache-maven\bin"
   ```

## Running the Application

### Build and Run:
```bash
C:\Users\radha\apache-maven\bin\mvn.cmd spring-boot:run
```

Or using the helper script:
```bash
run.bat spring-boot:run
```

### Build JAR file:
```bash
C:\Users\radha\apache-maven\bin\mvn.cmd clean package
```

### Run the JAR:
```bash
java -jar target\vendor-management-api-1.0.0.jar
```

## Verify Maven Installation

Run this command to verify:
```bash
C:\Users\radha\apache-maven\bin\mvn.cmd -version
```

You should see:
```
Apache Maven 3.9.5
Java version: 21.0.7
```

## Next Steps

1. **Make sure MySQL is running** on `localhost:3306`
2. **Verify database credentials** in `application.yml`
3. **Run the application** using one of the methods above
4. **Test the API** at `http://localhost:8080/vendor`

## Troubleshooting

If you encounter issues:
- Make sure Java 21 is installed and in PATH
- Verify MySQL is running and accessible
- Check `application.yml` for correct database credentials
- Review application logs for any errors

