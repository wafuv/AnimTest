# Anim Test

![Android](https://img.shields.io/badge/Android-7.0%2B-green.svg)
![Gradle](https://img.shields.io/badge/Gradle-9.1.0-blue.svg)
![License](https://img.shields.io/badge/License-MIT-yellow.svg)

A simple Android application designed for testing crash behavior and error handling. This app crashes immediately upon launch for demonstration purposes.

## Features

- ⚡ Instant crash on launch
- 🎨 Custom icon
- 📱 Android 7.0+ support
- 🛠️ Easy to build and modify
- 🧪 Perfect for crash testing frameworks

## Requirements

- Android SDK 35
- Java Development Kit (JDK) 21
- Gradle 9.1.0
- Android Studio or command line tools

## Installation

### Clone the repository

```bash
git clone https://github.com/sadd11/AnimTest.git
cd AnimTest
```

### Build the APK

```bash
./gradlew assembleDebug
```

The APK file will be generated at:
```
app/build/outputs/apk/debug/app-debug.apk
```

### Install on device

#### Using ADB:

```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

#### Using Gradle:

```bash
./gradlew installDebug
```

## How It Works

The application crashes immediately during the Activity initialization phase. The crash is triggered in the constructor of the MainActivity:

```java
public class MainActivity extends Activity {
    public MainActivity() {
        // Instant crash when the Activity is created
        throw new RuntimeException("INSTANT CRASH");
    }
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }
}
```

This approach ensures the crash happens at the earliest possible stage in the Activity lifecycle, making it ideal for testing crash reporting systems and error handling mechanisms.

## Project Structure

```
AnimTest/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/crashapp/
│   │       │   └── MainActivity.java
│   │       ├── res/
│   │       │   ├── mipmap-*/           # App icons
│   │       │   └── values/             # Resources
│   │       └── AndroidManifest.xml
│   └── build.gradle
├── gradle/
│   └── wrapper/
├── build.gradle
├── settings.gradle
└── README.md
```

## Usage

1. Install the APK on your Android device
2. Tap the app icon
3. The app will crash immediately
4. Check your crash reporting system or logcat for the crash details

## Building for Release

To build a release version:

```bash
./gradlew assembleRelease
```

The release APK will be at:
```
app/build/outputs/apk/release/app-release.apk
```

## Testing

This app is designed for testing purposes:
- Crash reporting integration
- Error handling validation
- Performance monitoring setup
- User experience during crashes

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Disclaimer

This application is designed for educational and testing purposes only. It should not be used in production environments or distributed to end users.

## Author

**sadd11** - GitHub: [@sadd11](https://github.com/sadd11)

## Acknowledgments

- Android SDK documentation
- Gradle build system
- Android development community
