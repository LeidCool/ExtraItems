# ExtraItems — Forge 1.12.2

Порт мода ExtraItems под Minecraft Forge 1.12.2.

## Требования

- JDK 8 (`JAVA_HOME` должен указывать на Java 8)
- Gradle Wrapper уже в проекте (Gradle 4.10.3)

## Сборка

```bat
set JAVA_HOME=C:\Users\leidc\.jdks\corretto-1.8.0_492
gradlew.bat setupDecompWorkspace
gradlew.bat build
```

JAR: `build/libs/extraitems-1.0.0.jar`

## Запуск клиента

```bat
gradlew.bat runClient
```

Нужны Avaritia 1.1x + CodeChickenLib (подтягиваются через CurseMaven).

## Отличия от 1.7.10

- Убраны halo/cosmic-рендеры Avaritia и предмет `eternal_singularity`
- Сингулярности и катализаторы остаются (двухслойная модель + `IItemColor`)
- Регистрация через `RegistryEvent`, модели через JSON
