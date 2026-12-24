<div align="center">

# :snowflake: FrostOpt

**Легкий мод для оптимизации производительности Minecraft на загрузчике Fabric**

[![Modrinth](https://img.shields.io/badge/Modrinth-Download-00AF5C)](https://modrinth.com/mod/frostopt)
[![CurseForge](https://img.shields.io/badge/CurseForge-Download-F16436)](https://www.curseforge.com/minecraft/mc-mods/frostopt)
[![GitHub Releases](https://img.shields.io/badge/GitHub-Releases-181717)](https://github.com/gEr123353/FrostOpt/releases)

</div>

---

## :sparkles: Основные возможности
* **Повышение FPS:** оптимизация конвейера рендеринга для более плавной картинки на любых ПК.
* **Оптимизация памяти:** снижение потребления ОЗУ и устранение микрофризов при прогрузке чанков.
* **Высокая совместимость:** отлично работает в связке с **Sodium**, **Lithium** и другими популярными модами.
* **Безопасность:** не изменяет ванильные механики игры и полностью безопасен для существующих миров.

## :clipboard: Требования

| Компонент | Версия / Ссылка |
| :--- | :--- |
| **Minecraft** | `1.21.4` |
| **Загрузчик** | [Fabric Loader](https://fabricmc.net) |
| **Обязательная библиотека** | [Fabric API](https://modrinth.com/mod/fabric-api/version/0.119.4+1.21.4) |

## :inbox_tray: Установка
1. Установите **Fabric Loader** для Minecraft `1.21.4`.
2. Скачайте **FrostOpt** с удобной для вас площадки:
   * [Страница на Modrinth](https://modrinth.com/mod/frostopt)
   * [Страница на CurseForge](https://www.curseforge.com/minecraft/mc-mods/frostopt)
   * [Раздел Releases на GitHub](https://github.com/gEr123353/FrostOpt/releases)
3. Скачайте и добавьте библиотеку **[Fabric API](https://modrinth.com/mod/fabric-api/version/0.119.4+1.21.4)**.
4. Переместите оба `.jar` файла в папку `.minecraft/mods` и запустите игру.

## :tools:  Сборка из исходного кода
Если вы хотите скомпилировать мод самостоятельно:
1. Клонируйте репозиторий или скачайте исходный код.
2. Откройте терминал в корневой папке проекта и выполните:
   ```bash
   ./gradlew build
   ```
3. Готовый файл появится в директории `build/libs/`.
