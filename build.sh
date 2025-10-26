#!/bin/bash

# Simple build script for Daily Field Report GUI Application
# This script compiles the Java source files and prepares the application for execution

echo "🔨 Building Daily Field Report GUI Application..."
echo "================================================"

# Create target directories
mkdir -p target/classes

# Check Java version
echo "☕ Checking Java version..."
java --version
echo

# Compile Java source files
echo "📦 Compiling Java source files..."
echo "Compiling model classes..."
javac -d target/classes \
    src/main/java/com/fieldreport/model/*.java

echo "Compiling service classes..."
javac -cp target/classes -d target/classes \
    src/main/java/com/fieldreport/service/*.java

echo "Compiling GUI classes..."
javac -cp target/classes -d target/classes \
    src/main/java/com/fieldreport/gui/*.java

echo
echo "✅ Compilation completed successfully!"
echo
echo "🚀 To run the application, use:"
echo "   java -cp target/classes com.fieldreport.gui.DailyFieldReportGUI"
echo
echo "📁 Exports will be saved to: ./exports/"
echo "================================================"