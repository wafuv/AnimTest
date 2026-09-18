# Anim Test - Android приложение которое мгновенно вылетает

Это простое Android приложение, которое мгновенно вылетает при запуске.

## Как собрать и запустить

Для сборки и запуска этого приложения вам понадобятся:

1. Android SDK (установлен на E:\AndroidSDK)
2. Java Development Kit (JDK) 21 (установлен на C:\Program Files\Java\jdk-21)
3. Gradle 9.1.0

### Переменные окружения

Установите следующие переменные окружения перед сборкой:

```bash
set ANDROID_HOME=E:\AndroidSDK
set ANDROID_SDK_ROOT=E:\AndroidSDK
set JAVA_HOME=C:\Program Files\Java\jdk-21
```

### Сборка через Gradle

Перейдите в директорию проекта и выполните:

```bash
cd E:\Tipo zagruzki\piton\animtest\CrashApp
gradlew.bat assembleDebug
```

Готовый APK файл будет находиться в:
`E:\Tipo zagruzki\piton\animtest\CrashApp\app\build\outputs\apk\debug\app-debug.apk`

### Установка на устройство

```bash
gradlew.bat installDebug
```

Или вручную через ADB:

```bash
adb install app-debug.apk
```

## Как это работает

Приложение использует простое деление на ноль в методе `onCreate` главной активности:

```java
int crash = 1 / 0;
```

Это вызывает `ArithmeticException` и приложение мгновенно вылетает.

## Примечание

Все файлы проекта находятся на диске E:\ как и было запрошено. Android SDK также установлен на диск E:\AndroidSDK.
