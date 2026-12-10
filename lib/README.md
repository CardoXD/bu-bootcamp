# JUnit setup

This project uses JUnit Platform Console Standalone 6.1.3 and Java 17 or later.

From the repository root, download the JAR into this directory.

PowerShell (Windows):

```powershell
$jar = "lib/junit-platform-console-standalone-6.1.3.jar"
Invoke-WebRequest "https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-console-standalone/6.1.3/junit-platform-console-standalone-6.1.3.jar" -OutFile $jar
New-Item -ItemType Directory -Force build | Out-Null
javac -cp $jar -d build module2/GradeAnalyzer.java module2/GradeAnalyzerTest.java module3/Contact.java module3/ContactTest.java
java -jar $jar execute --class-path build --scan-class-path --details tree --fail-if-no-tests
```

Bash (macOS/Linux):

```bash
jar=lib/junit-platform-console-standalone-6.1.3.jar
curl --fail --location https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-console-standalone/6.1.3/junit-platform-console-standalone-6.1.3.jar -o "$jar"
mkdir -p build
javac -cp "$jar" -d build module2/GradeAnalyzer.java module2/GradeAnalyzerTest.java module3/Contact.java module3/ContactTest.java
java -jar "$jar" execute --class-path build --scan-class-path --details tree --fail-if-no-tests
```

For VS Code, use Java: Configure Classpath and select the downloaded JAR.
