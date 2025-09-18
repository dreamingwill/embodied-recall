#!/bin/bash

# EmbodiedRecall Release APK Build Script
# 用于构建Release版APK，可以分享给别人

echo "🚀 开始构建 EmbodiedRecall Release APK..."

# 清理之前的构建
echo "🧹 清理之前的构建..."
./gradlew clean

# 构建Release APK
echo "📦 构建Release APK..."
./gradlew assembleRelease

# 检查APK是否构建成功
RELEASE_APK="app/build/outputs/apk/release/app-release.apk"
if [ -f "$RELEASE_APK" ]; then
    echo "✅ Release APK 构建成功!"
    
    # 创建输出目录
    OUTPUT_DIR="release_apk"
    mkdir -p "$OUTPUT_DIR"
    
    # 生成带时间戳的文件名
    TIMESTAMP=$(date +"%Y%m%d_%H%M%S")
    FINAL_APK="$OUTPUT_DIR/EmbodiedRecall_v1.0_${TIMESTAMP}.apk"
    
    # 复制APK到输出目录
    cp "$RELEASE_APK" "$FINAL_APK"
    
    # 显示APK信息
    echo ""
    echo "📱 APK 信息:"
    echo "   文件位置: $(realpath "$FINAL_APK")"
    echo "   文件大小: $(du -h "$FINAL_APK" | cut -f1)"
    echo ""
    echo "🎉 APK 已准备好分享!"
    echo "   可以直接发送这个文件给别人安装:"
    echo "   $(realpath "$FINAL_APK")"
    echo ""
    echo "📋 安装说明:"
    echo "   1. 将APK文件发送给其他人"
    echo "   2. 在Android设备上允许'未知来源'安装"
    echo "   3. 点击APK文件进行安装"
    
else
    echo "❌ Release APK 构建失败!"
    echo "请检查错误信息并重试"
    exit 1
fi
