<p align="center">
  <img src="src/main/resources/assets/logo.png" alt="ExtraItems Logo" width="280">
</p>

<h1 align="center">ExtraItems</h1>

<p align="center">
  <b>Кастомные предметы для Minecraft 1.7.10</b><br>
  Материалы, ядра, компоненты, сингулярности и ресурсы для крафтов, китов и серверных сборок
</p>

<p align="center">
  <img alt="Minecraft" src="https://img.shields.io/badge/Minecraft-1.7.10-brightgreen?style=for-the-badge">
  <img alt="Forge" src="https://img.shields.io/badge/Forge-10.13.4.1614-orange?style=for-the-badge">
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

---

## О моде

**ExtraItems** — модификация для **Minecraft 1.7.10 (Forge)**, которая добавляет большой набор уникальных предметов и блоков.  
Они предназначены для использования в крафтах, наградных китах, квестах, кастомных рецептах и интеграциях с другими модами.

Мод хорошо подходит для:
- модовых / PvP / RPG сборок;
- серверов с кастомным прогрессом;
- аддонов к end-game контенту (в т.ч. вокруг **Avaritia**).

Автор: **[LeidCool](https://leidcool.github.io/portfolio/)**

---

## Особенности

- Большой набор кастомных предметов с собственными текстурами
- Отдельная вкладка в креативе — **ExtraItems**
- Поддержка локализаций: **русский** и **английский**
- Интеграция с **Avaritia** (спецэффекты, сингулярности, cosmic/halo-рендер)
- Удобный набор материалов для крафтов, китов и серверных систем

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
Большой набор сингулярностей (в т.ч. связанные с Avaritia), а также особые варианты вроде Pearl / Amorphous / Cosmic Singularity.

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
| Minecraft | **1.7.10** |
| Minecraft Forge | **10.13.4.1614** (рекомендуется) |
| Java | **8** |
| Avaritia | **Обязательная зависимость** |

> Без **Avaritia** мод не запустится (`required-after:Avaritia`).

---

## Установка (для игроков)

1. Установите **Minecraft 1.7.10** и **Forge**.
2. Установите мод **Avaritia**.
3. Скачайте jar-файл **ExtraItems**.
4. Положите его в папку `mods`.
5. Запустите игру.

---

## Сборка из исходников

### Что понадобится
- JDK **8**
- Git
- JAR зависимости **Avaritia** (dev/runtime) для папки `libs`

### Шаги

```bash
git clone <url-репозитория> ExtraItems
cd ExtraItems
```

Положите jar **Avaritia** в папку:

```text
libs/
```

Пример ожидаемого файла:

```text
libs/Avaritia-1.13-dev.jar
```

> Папка `libs/` намеренно **не хранится в Git** (см. `.gitignore`).  
> Зависимости нужно добавить локально перед сборкой.

Далее:

```bash
./gradlew setupDecompWorkspace
./gradlew build
```

На Windows:

```bat
gradlew.bat setupDecompWorkspace
gradlew.bat build
```

Готовый артефакт появится в:

```text
build/libs/
```

Для разработки в IntelliJ IDEA:

```bash
./gradlew genIntellijRuns
```

---

## Структура проекта

```text
ExtraItems/
├── libs/                         # локальные зависимости (не в Git)
├── src/main/java/                # исходный код мода
│   └── com/leidcool/extraitems/
├── src/main/resources/
│   ├── mcmod.info
│   └── assets/extraitems/        # текстуры, lang, ресурсы
├── build.gradle
├── settings.gradle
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
  Made with ♥ for Minecraft 1.7.10<br>
  <b>ExtraItems</b> by LeidCool
</p>
