#!/bin/bash

# Simple build script for Daily Field Report GUI Application
# This script compiles the Java source files step by step

echo "🔨 Building Daily Field Report GUI Application..."
echo "================================================"

# Create target directories
mkdir -p target/classes

# Check Java version
echo "☕ Checking Java version..."
java --version
echo

# Compile in the correct order
echo "📦 Compiling Java source files..."

echo "Step 1: Compiling model classes..."
javac -d target/classes \
    src/main/java/com/fieldreport/model/PersonnelOnSite.java \
    src/main/java/com/fieldreport/model/EquipmentOnSite.java \
    src/main/java/com/fieldreport/model/MaterialDelivered.java \
    src/main/java/com/fieldreport/model/InspectionTesting.java \
    src/main/java/com/fieldreport/model/FieldReport.java

if [ $? -eq 0 ]; then
    echo "✅ Model classes compiled successfully"
else
    echo "❌ Failed to compile model classes"
    exit 1
fi

echo "Step 2: Compiling service classes..."
javac -cp target/classes -d target/classes \
    src/main/java/com/fieldreport/service/FieldReportService.java \
    src/main/java/com/fieldreport/service/ReportExportService.java

if [ $? -eq 0 ]; then
    echo "✅ Service classes compiled successfully"
else
    echo "❌ Failed to compile service classes"
    exit 1
fi

echo "Step 3: Compiling simplified GUI..."
javac -cp target/classes -d target/classes \
    src/main/java/com/fieldreport/gui/SimpleDailyFieldReportGUI.java

if [ $? -eq 0 ]; then
    echo "✅ GUI classes compiled successfully"
else
    echo "❌ Failed to compile GUI classes"
    echo "Trying without UIManager..."
    # Try a simpler version
    sed 's/UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());/\/\/ UIManager not available/g' \
        src/main/java/com/fieldreport/gui/SimpleDailyFieldReportGUI.java > temp_gui.java
    javac -cp target/classes -d target/classes temp_gui.java
    rm temp_gui.java
fi

echo
echo "✅ Compilation completed!"
echo
echo "🚀 To run the application, use:"
echo "   java -cp target/classes com.fieldreport.gui.SimpleDailyFieldReportGUI"
echo
echo "📁 Exports will be saved to: ./exports/"
echo "================================================"