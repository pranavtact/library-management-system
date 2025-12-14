#!/bin/bash
# Library Management System - Build Script for Unix/Linux/Mac

echo "Building Library Management System..."
echo ""

# Create bin directory if it doesn't exist
mkdir -p bin

# Compile all Java files
echo "Compiling Java source files..."
javac -d bin -encoding UTF-8 \
  src/App.java \
  src/models/*.java \
  src/services/*.java \
  src/patterns/factory/*.java \
  src/patterns/observer/*.java \
  src/library/*.java

if [ $? -ne 0 ]; then
    echo ""
    echo "Build FAILED!"
    exit 1
fi

echo ""
echo "Build SUCCESSFUL!"
echo ""
echo "To run the application, use:"
echo "   java -cp bin App"
echo ""
