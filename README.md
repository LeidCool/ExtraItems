<p align="center">
  <img src="src/main/resources/assets/logo.png" alt="ExtraItems Logo" width="280">
</p>

<h1 align="center">ExtraItems</h1>

<p align="center">
  <b>Кастомные предметы для Minecraft 1.12.2</b><br>
  Материалы, ядра, компоненты, сингулярности и ресурсы для крафтов, китов и серверных сборок
</p>

<p align="center">
  <img alt="Minecraft" src="https://img.shields.io/badge/Minecraft-1.12.2-brightgreen?style=for-the-badge">
  <img alt="Forge" src="https://img.shields.io/badge/Forge-14.23.5.2847-orange?style=for-the-badge">
  <img alt="Version" src="https://img.shields.io/badge/Version-1.0.0-blue?style=for-the-badge">
  <img alt="Mod ID" src="https://img.shields.io/badge/Mod%20ID-extraitems-informational?style=for-the-badge">
</p>

<p align="center">
  <!-- TODO: замените # на реальные ссылки -->
  <a href="#"><img alt="CurseForge" src="https://img.shields.io/badge/CurseForge-page-F16436?style=for-the-badge&logo=curseforge&logoColor=white"></a>
  <a href="#"><img alt="Modrinth" src="https://img.shields.io/badge/Modrinth-page-00AF5C?style=for-the-badge&logo=modrinth&logoColor=white"></a>
</p>

---

## Ссылки

| Площадка | Ссылка |
|----------|--------|
| CurseForge | `TODO: вставить ссылку на страницу мода` |
| Modrinth | `TODO: вставить ссылку на страницу мода` |
| Портфолио | [leidcool.github.io/portfolio](https://leidcool.github.io/portfolio/) |
| Ветка 1.7.10 | [github.com/LeidCool/ExtraItems/tree/1.7.10](https://github.com/LeidCool/ExtraItems/tree/1.7.10) |

---

## О моде

**ExtraItems** — модификация для **Minecraft 1.12.2 (Forge)**, которая добавляет большой набор уникальных предметов и блоков.  
Они предназначены для использования в крафтах, наградных китах, квестах, кастомных рецептах и интеграциях с другими модами.

Это порт линейки ExtraItems с **1.7.10**. Мод хорошо подходит для:
- модовых / PvP / RPG сборок;
- серверов с кастомным прогрессом;
- аддонов к end-game контенту (в т.ч. вокруг **Avaritia**).

Автор: **[LeidCool](https://leidcool.github.io/portfolio/)**

---

## Особенности

- Большой набор кастомных предметов с собственными текстурами
- Отдельная вкладка в креативе — **ExtraItems** (предметы идут в заданном порядке)
- Поддержка локализаций: **русский** и **английский**
- Интеграция с **Avaritia 1.1x**: катализаторы и цветные сингулярности появляются только при установленном моде
- Удобный набор материалов для крафтов, китов и серверных систем

> По сравнению с версией 1.7.10 убраны halo/cosmic-рендеры Avaritia и предмет **Cosmic Singularity** (`eternal_singularity`). Сами сингулярности и их текстуры сохранены.

---

## Содержимое

### Материя и катализаторы
Природная, небесная, космическая и infinity-материя, а также демонический / небесный катализаторы, катализаторы света и тьмы.

### Ядра
Возбуждённые ядра (advanced, hybrid, ultimate, quantum, spectral и др.), а также primal / proto / fission / plasma / hyperphysical-ядра.

### Тех-компоненты
Улучшенные, продвинутые, совершенные и мифические компоненты, процессоры, драгоценные модули и микросхемы.

### Драконьи / иридиевые материалы
Электросхемы, иридиевые сферы и пластины веток Wyvern / Draconic / Chaotic, колбы с драконьей эссенцией, осколки и «всевидящие очи» огненного и ледяного драконов.

### Мифология и ресурсы
Лепестки и ядра Мидгарда / Асгарда / Хельхейма, руны, слитки (Посейдон, Гефест и др.), минералы, капли бесконечности и другие редкие ресурсы.

### Сингулярности
Большой набор цветных сингулярностей (двухслойная модель + tint), а также Pearl / Amorphous Singularity.

### Блоки
- Асгардская древесина  
- Хельхеймовская древесина  
- Мидгардская древесина  

> Полный список отображаемых названий — в файлах локализации:  
> `src/main/resources/assets/extraitems/lang/`

---

## Требования

| Компонент | Версия / примечание |
|-----------|---------------------|
| Minecraft | **1.12.2** |
| Minecraft Forge | **14.23.5.2847** (рекомендуется) |
| Java | **8** |
| Avaritia 1.1x | **Обязательная зависимость** |
| CodeChickenLib | **Обязательная зависимость** (нужна для Avaritia 1.1x) |

> Без **Avaritia** мод не запустится (`required-after:avaritia`).

---

## Установка (для игроков)

1. Установите **Minecraft 1.12.2** и **Forge**.
2. Установите **CodeChickenLib** и **Avaritia 1.1x**.
3. Скачайте jar-файл **ExtraItems**.
4. Положите его в папку `mods`.
5. Запустите игру.

---

## Сборка из исходников

### Что понадобится
- JDK **8** (`JAVA_HOME` должен указывать на Java 8)
- Git

Avaritia 1.1x и CodeChickenLib подтягиваются через **CurseMaven** — класть jar в `libs/` не нужно.

### Шаги

```bash
git clone -b 1.12.2 <url-репозитория> ExtraItems
cd ExtraItems
```

Далее:

```bash
./gradlew setupDecompWorkspace
./gradlew build
```

На Windows:

```bat
set JAVA_HOME=C:\Users\leidc\.jdks\corretto-1.8.0_492
gradlew.bat setupDecompWorkspace
gradlew.bat build
```

Готовый артефакт появится в:

```text
build/libs/extraitems-1.0.0.jar
```

Для запуска клиента:

```bat
gradlew.bat runClient
```

---

## Структура проекта

```text
ExtraItems/
├── src/main/java/                # исходный код мода
│   └── com/leidcool/extraitems/
├── src/main/resources/
│   ├── mcmod.info
│   └── assets/extraitems/        # модели, текстуры, lang
├── build.gradle
├── settings.gradle
├── gradle.properties
└── README.md
```

- **Mod ID:** `extraitems`
- **Package:** `com.leidcool.extraitems`
- **Version:** `1.0.0`

---

## Локализация

| Язык | Файл |
|------|------|
| English | `assets/extraitems/lang/en_US.lang` |
| Русский | `assets/extraitems/lang/ru_RU.lang` |

Если добавляете новые предметы — не забудьте прописать названия в обоих файлах.

---

## Обратная связь

Нашли баг или хотите предложить предмет/идею?  
Создайте Issue в репозитории или напишите автору.

Также можно оставить отзыв на страницах мода:
- CurseForge — `TODO: ссылка`
- Modrinth — `TODO: ссылка`

Портфолио: [leidcool.github.io/portfolio](https://leidcool.github.io/portfolio/)

---

## Лицензия

Проект распространяется под лицензией [MIT License](LICENSE).

---

<p align="center">
  Made with ♥ for Minecraft 1.12.2<br>
  <b>ExtraItems</b> by LeidCool
</p>
