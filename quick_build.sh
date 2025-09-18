#!/bin/bash

# Quick APK Build Script
# Simple script for quick debug APK builds

echo "🚀 Building EmbodiedRecall APK..."

# Clean and build
./gradlew clean assembleDebug

# Check if successful
if [ -f "app/build/outputs/apk/debug/app-debug.apk" ]; then
    echo "✅ APK built successfully!"
    echo "📱 APK location: $(realpath app/build/outputs/apk/debug/app-debug.apk)"
    echo "📏 APK size: $(du -h app/build/outputs/apk/debug/app-debug.apk | cut -f1)"
    echo ""
    echo "To install on device:"
    echo "adb install \"$(realpath app/build/outputs/apk/debug/app-debug.apk)\""
else
    echo "❌ Build failed!"
    exit 1
fi
