#!/bin/bash
# Compilation script for Boomerang Australia refactored solution

echo "================================"
echo "Compiling Boomerang Australia"
echo "================================"

# Create bin directory if it doesn't exist
mkdir -p bin

# Compile all source files
echo "Compiling source files..."
javac -d bin -sourcepath src $(find src -name "*.java")

if [ $? -eq 0 ]; then
    echo "✓ Compilation successful!"
    echo ""
    echo "To run the game:"
    echo "  java -cp bin com.boomerang.BoomerangGame <numPlayers> <numBots>"
    echo ""
    echo "Examples:"
    echo "  java -cp bin com.boomerang.BoomerangGame 2 0   # 2 human players"
    echo "  java -cp bin com.boomerang.BoomerangGame 4 2   # 2 humans + 2 bots"
else
    echo "✗ Compilation failed"
    exit 1
fi
