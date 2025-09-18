# EmbodiedRecall APK 构建说明

## 📱 快速构建分享版 APK

### 方法 1: 最简单的方式

```bash
./share_apk.sh
```

- 构建 Release 版 APK
- 保存到 `share/EmbodiedRecall.apk`
- 可以直接分享给别人

### 方法 2: 详细构建

```bash
./build_release.sh
```

- 构建 Release 版 APK
- 带时间戳的文件名
- 显示详细的 APK 信息

### 方法 3: 调试版构建

```bash
./quick_build.sh
```

- 构建 Debug 版 APK
- 用于开发测试

## 📋 使用说明

### 构建 APK

1. 在项目根目录运行构建脚本
2. APK 文件会生成在相应的输出目录
3. 可以直接分享 APK 文件

### 安装 APK

1. 将 APK 文件发送给其他人
2. 在 Android 设备上允许"未知来源"安装
3. 点击 APK 文件进行安装

## 📁 输出目录

- `share/` - 分享版 APK (最简单)
- `release_apk/` - 带时间戳的 Release 版 APK
- `build_output/` - 详细构建输出

## ⚠️ 注意事项

- Release 版 APK 需要签名才能安装
- 如果遇到签名问题，可能需要配置签名密钥
- 建议在真机上测试 APK 安装
