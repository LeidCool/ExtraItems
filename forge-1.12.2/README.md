# ExtraItems — Forge 1.12.2

Порт ExtraItems под Minecraft Forge 1.12.2. Исходник 1.7.10 лежит в корне репозитория.

## Сборка

Нужен JDK 8.

```bat
set JAVA_HOME=C:\Users\leidc\.jdks\corretto-1.8.0_492
gradlew.bat setupDecompWorkspace
gradlew.bat build
```

JAR: `build/libs/extraitems-1.0.0.jar`

## Запуск

```bat
gradlew.bat runClient
```

Нужны Avaritia 1.1x и CodeChickenLib (подтягиваются через CurseMaven).
