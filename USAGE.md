# Usage

## Compile (PowerShell)

Ensure JDK is installed and `javac` available:

- `java -version`
- `javac -version`

Compile all sources to `out/`:

```
$srcs = Get-ChildItem -Path src -Recurse -Filter *.java | Select -Expand FullName
if (!(Test-Path out)) { New-Item -ItemType Directory -Path out | Out-Null }
javac -Xlint:all -d out $srcs
```

## Run

```
java -cp out edu.ccrm.cli.Main
```

## Sample Data

- `data/students.csv`
- `data/courses.csv`

## Demo Steps

1. Start app
2. Option 4 to export initial data (or import code can be extended)
3. Option 1/2 to add students/courses
4. Option 3 to enroll, then print transcript
5. Option 5 to backup and show total size
