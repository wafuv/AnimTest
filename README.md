# Anim Test

![Android](https://img.shields.io/badge/Android-7.0%2B-green.svg)
![Gradle](https://img.shields.io/badge/Gradle-9.1.0-blue.svg)
![License](https://img.shields.io/badge/License-MIT-yellow.svg)

A simple Android application designed for testing app open/close animations. This app provides a clean interface to observe and test the smoothness and behavior of launch and exit animations on different Android devices and ROMs.

## Features

- 🎨 Clean, minimal interface for animation testing
- 📱 Simple open/close cycle for consistent testing
- 🎯 Optimized for testing animation performance
- 🛠️ Easy to build and modify
- 🧪 Perfect for UI/UX animation testing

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

The application provides a simple interface with:
- A title displaying "Animation Test App"
- A "Close App" button to exit the application

This allows you to repeatedly open and close the app to test:
- Launch animation smoothness
- Exit animation behavior
- Transition effects
- Performance consistency

```java
public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Create simple layout for animation testing
        android.widget.LinearLayout layout = new android.widget.LinearLayout(this);
        layout.setOrientation(android.widget.LinearLayout.VERTICAL);
        layout.setGravity(android.view.Gravity.CENTER);
        
        TextView textView = new TextView(this);
        textView.setText("Animation Test App");
        textView.setTextSize(24);
        textView.setGravity(android.view.Gravity.CENTER);
        
        Button closeButton = new Button(this);
        closeButton.setText("Close App");
        closeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Triggers exit animation
            }
        });
        
        layout.addView(textView);
        layout.addView(closeButton);
        
        setContentView(layout);
    }
}
```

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
2. Tap the app icon to launch and observe the open animation
3. Tap "Close App" button to exit and observe the close animation
4. Repeat as needed for consistent testing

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
- Animation smoothness validation
- Performance monitoring
- UI/UX testing across different devices
- ROM-specific animation behavior comparison

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Author

**sadd11** - GitHub: [@sadd11](https://github.com/sadd11)

## Acknowledgments

- Android SDK documentation
- Gradle build system
- Android development community
.
