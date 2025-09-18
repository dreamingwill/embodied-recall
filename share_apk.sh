#!/bin/bash

# 快速构建分享版APK
echo "📱 构建 EmbodiedRecall 分享版APK..."

# 构建Release APK
./gradlew assembleRelease

# 检查并复制APK
if [ -f "app/build/outputs/apk/release/app-release.apk" ]; then
    # 创建分享目录
    mkdir -p share
    
    # 复制并重命名APK
    cp "app/build/outputs/apk/release/app-release.apk" "share/EmbodiedRecall.apk"
    
    echo "✅ 完成! APK已保存到:"
    echo "   $(realpath share/EmbodiedRecall.apk)"
    echo ""
    echo "📤 现在可以分享这个APK文件了!"
else
    echo "❌ 构建失败!"
fi
