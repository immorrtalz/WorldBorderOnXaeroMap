<img src="https://github.com/immorrtalz/WorldBorderOnXaeroMap/raw/promo/ReadmeHeader.png" alt="WorldBorderOnXaeroMap"/>

[![Total Downloads on GitHub](https://img.shields.io/github/downloads/immorrtalz/WorldBorderOnXaeroMap/total?label=total%20downloads%20on%20GitHub&color=blue)](https://github.com/immorrtalz/WorldBorderOnXaeroMap/releases)
[![License](https://img.shields.io/badge/license-GPL%20v3-goldenrod)](https://www.gnu.org/licenses/gpl-3.0.html)

[![Available for](https://img.shields.io/badge/available%20for-NeoForge-orange)](https://modrinth.com/mod/worldborderonxaeromap/versions)
[![Available for](https://img.shields.io/badge/MC-1.21%20%7C%201.21.1%20%7C%201.21.3%20%7C%201.21.4%20%7C%201.21.5%20%7C%201.21.8%20%7C%201.21.10%20%7C%201.21.11-blue)](https://modrinth.com/mod/worldborderonxaeromap/versions)

---

A simple addon for the [Xaero's World Map](https://modrinth.com/mod/xaeros-world-map), which draws the world border you could see on the map.

> ### Effect on removal
> This mod is **safe to remove**.

<br>

<img src="https://github.com/immorrtalz/WorldBorderOnXaeroMap/raw/promo/screenshots/1.jpg" alt="World map view"/>

<br>

## ✨ Features
- Integration with the **[Xaero's World Map](https://modrinth.com/mod/xaeros-world-map)**
- Shows the current world border

## 🔧 Configuration
The mod has a config file at `config/worldborderonxaeromap.toml`.\
Options:
- `worldBorderThickness` - constant [1 ... 16] integer value of the world border width on the screen
- `worldBorderColor` - `DEFAULT` or one of the 16 vanilla colors. Default will make the border have its actual in-game color
- `outsideWorldBorderOpacity` - constant [0.0 ... 1.0] value of the outside area shading. 0.0 is no shading, 1.0 is fully black

## 🔗 Dependencies
- [Xaero's World Map](https://modrinth.com/mod/xaeros-world-map) (<ins>client only</ins>)

## 📫 Contacts
If you are experiencing any problems or have suggestions, feel free to open an issue on [GitHub](https://github.com/immorrtalz/WorldBorderOnXaeroMap/issues).

## ⚖️ License
Except where otherwise stated, the content of this repository is provided under the [GNU GPLv3 license](https://www.gnu.org/licenses/gpl-3.0.html).

## ✨ AI use
This project is being created with manual labor, except for individual code pieces. Such code is marked with a comment on top of a file - see the [source code](https://github.com/immorrtalz/WorldBorderOnXaeroMap) on GitHub.

## 🛠️ Build the mod yourself
See [BUILD.md](./BUILD.md)

## 🪄 Add another MC version support

1. Set the shared `xaero_version` in the root `gradle.properties`.
2. Register Minecraft versions once in `settings.gradle`.
3. Put the matching NeoForge and Parchment versions in `versions/<minecraft>/gradle.properties`. Check the NeoForge MDK and Xaero Maven repository before adding a target.
4. Implement necessary changes with conditionals, aligned with Xaero's render code.
5. The dependency range in `src/main/templates/META-INF/neoforge.mods.toml` is separate from the Xaero version used to compile.
6. Build and test it

---

Not associated with or approved by Mojang, Microsoft and/or [thexaero](https://modrinth.com/user/thexaero).

*P. S. The mod screenshots might have been done with my resourcepack on, so buttons and other UI elements might have non-vanilla look*