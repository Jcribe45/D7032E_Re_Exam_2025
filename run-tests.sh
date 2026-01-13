#!/bin/bash
# Test runner script for Boomerang Australia refactored solution

echo "================================"
echo "Running Unit Tests"
echo "================================"

# Check if JUnit is available
JUNIT_JAR="lib/junit-4.13.2.jar"
HAMCREST_JAR="lib/hamcrest-core-1.3.jar"

if [ ! -f "$JUNIT_JAR" ]; then
    echo "ERROR: JUnit not found at $JUNIT_JAR"
    echo ""
    echo "Please download JUnit 4.13.2 and place it in the lib/ directory:"
    echo "  mkdir -p lib"
    echo "  wget https://repo1.maven.org/maven2/junit/junit/4.13.2/junit-4.13.2.jar -P lib/"
    echo "  wget https://repo1.maven.org/maven2/org/hamcrest/hamcrest-core/1.3/hamcrest-core-1.3.jar -P lib/"
    exit 1
fi

# Make sure source code is compiled first
if [ ! -d "bin" ]; then
    echo "Source code not compiled. Running compile.sh first..."
    ./compile.sh
    if [ $? -ne 0 ]; then
        echo "✗ Source compilation failed"
        exit 1
    fi
fi

# Create bin-test directory if it doesn't exist
mkdir -p bin-test

# Compile tests (include bin directory for source classes)
echo "Compiling tests..."

# For Windows compatibility, use semicolon on Windows, colon on Unix
if [[ "$OSTYPE" == "msys" ]] || [[ "$OSTYPE" == "win32" ]]; then
    SEP=";"
else
    SEP=":"
fi

javac -cp "bin${SEP}${JUNIT_JAR}${SEP}${HAMCREST_JAR}" \
      -d bin-test \
      test/com/boomerang/scoring/*.java

if [ $? -ne 0 ]; then
    echo "✗ Test compilation failed"
    echo ""
    echo "Common issues:"
    echo "  1. Make sure source code is compiled (run ./compile.sh)"
    echo "  2. Check that JUnit jars are in lib/ directory"
    echo "  3. Verify test files are in test/com/boomerang/scoring/"
    exit 1
fi

echo "✓ Tests compiled successfully"
echo ""
echo "Running tests..."
echo "--------------------------------"

# Run tests
java -cp "bin${SEP}bin-test${SEP}${JUNIT_JAR}${SEP}${HAMCREST_JAR}" \
     org.junit.runner.JUnitCore \
     com.boomerang.scoring.ThrowCatchScoringTest \
     com.boomerang.scoring.CollectionsScoringTest \
     com.boomerang.scoring.AnimalsScoringTest

if [ $? -eq 0 ]; then
    echo ""
    echo "================================"
    echo "✓ All tests passed!"
    echo "================================"
else
    echo ""
    echo "================================"
    echo "✗ Some tests failed"
    echo "================================"
    exit 1
fi
