#!/bin/bash

# EmbodiedRecall APK Build Script
# This script builds and packages the Android APK

set -e  # Exit on any error

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Function to print colored output
print_status() {
    echo -e "${BLUE}[INFO]${NC} $1"
}

print_success() {
    echo -e "${GREEN}[SUCCESS]${NC} $1"
}

print_warning() {
    echo -e "${YELLOW}[WARNING]${NC} $1"
}

print_error() {
    echo -e "${RED}[ERROR]${NC} $1"
}

# Check if we're in the right directory
if [ ! -f "gradlew" ]; then
    print_error "gradlew not found. Please run this script from the project root directory."
    exit 1
fi

print_status "Starting EmbodiedRecall APK build process..."

# Clean previous builds
print_status "Cleaning previous builds..."
./gradlew clean

# Make gradlew executable
chmod +x gradlew

# Build debug APK
print_status "Building debug APK..."
./gradlew assembleDebug

# Check if APK was created
APK_PATH="app/build/outputs/apk/debug/app-debug.apk"
if [ -f "$APK_PATH" ]; then
    print_success "Debug APK built successfully!"
    
    # Get APK size
    APK_SIZE=$(du -h "$APK_PATH" | cut -f1)
    print_status "APK size: $APK_SIZE"
    
    # Get APK path
    FULL_PATH=$(realpath "$APK_PATH")
    print_status "APK location: $FULL_PATH"
    
    # Create output directory if it doesn't exist
    OUTPUT_DIR="build_output"
    mkdir -p "$OUTPUT_DIR"
    
    # Copy APK to output directory with timestamp
    TIMESTAMP=$(date +"%Y%m%d_%H%M%S")
    OUTPUT_APK="$OUTPUT_DIR/EmbodiedRecall_${TIMESTAMP}.apk"
    cp "$APK_PATH" "$OUTPUT_APK"
    
    print_success "APK copied to: $OUTPUT_APK"
    
    # Optional: Build release APK (requires signing)
    read -p "Do you want to build release APK? (y/N): " -n 1 -r
    echo
    if [[ $REPLY =~ ^[Yy]$ ]]; then
        print_status "Building release APK..."
        ./gradlew assembleRelease
        
        RELEASE_APK_PATH="app/build/outputs/apk/release/app-release.apk"
        if [ -f "$RELEASE_APK_PATH" ]; then
            RELEASE_OUTPUT_APK="$OUTPUT_DIR/EmbodiedRecall_Release_${TIMESTAMP}.apk"
            cp "$RELEASE_APK_PATH" "$RELEASE_OUTPUT_APK"
            print_success "Release APK copied to: $RELEASE_OUTPUT_APK"
        else
            print_warning "Release APK not found. You may need to configure signing."
        fi
    fi
    
    # List all APKs in output directory
    print_status "All APKs in output directory:"
    ls -lh "$OUTPUT_DIR"/*.apk 2>/dev/null || print_warning "No APKs found in output directory"
    
    print_success "Build process completed successfully!"
    print_status "You can now install the APK on your Android device:"
    print_status "adb install \"$OUTPUT_APK\""
    
else
    print_error "APK build failed! Check the error messages above."
    exit 1
fi
