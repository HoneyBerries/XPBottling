# XP Bottling

[![build](https://github.com/HoneyBerries/XPBottling/actions/workflows/build.yml/badge.svg)](https://github.com/HoneyBerries/XPBottling/actions/workflows/build.yml)
[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](LICENSE)

A lightweight Paper plugin for Minecraft **26.3** that lets players store their experience into experience bottles.

Available on [Modrinth](https://modrinth.com/plugin/xp-bottling).

## How it works

1. Hold a glass bottle in your main hand.
2. Right-click an enchanting table.
3. The plugin takes **7 XP points** (configurable), consumes the glass bottle (configurable) and gives you an experience bottle, with a sound effect.

7 XP is the average a thrown experience bottle gives back (it drops 3 to 11 points), so bottling is roughly lossless.

Players without the permission or without enough XP get a chat message instead. The enchanting table menu does not open while you hold a glass bottle.

## Compatibility

| Requirement | Version |
|-------------|---------|
| Minecraft | 26.3 |
| Server software | Paper and forks (Folia, Purpur) |
| Java | 25 |

## Commands

| Command | Permission | Description |
|---------|------------|-------------|
| `/xpbottling reload` | `xpbottling.reload` | Reload `config.yml` |

## Permissions

| Permission | Default | Description |
|------------|---------|-------------|
| `xpbottling.use` | everyone | Bottle XP at an enchanting table |
| `xpbottling.reload` | op | Use `/xpbottling reload` |

## Configuration

`plugins/XPBottling/config.yml` is created on first start. Apply changes with `/xpbottling reload`.

| Option | Default | Description |
|--------|---------|-------------|
| `xp-cost` | `7` | XP points taken per bottle (minimum 1) |
| `consume-bottle` | `true` | Whether one glass bottle is consumed per bottling |

## Installation

1. Download the latest jar from [Modrinth](https://modrinth.com/plugin/xp-bottling) or [GitHub Releases](https://github.com/HoneyBerries/XPBottling/releases).
2. Put it in your server's `plugins` folder.
3. Start the server.

## Building from source

Requires JDK 25. The Gradle wrapper is included, so no Gradle install is needed.

```sh
git clone https://github.com/HoneyBerries/XPBottling.git
cd XPBottling
./gradlew build
```

The jar is written to `build/libs/xp-bottling-<version>.jar` (on Windows, use `gradlew.bat build`).

## Releases

Pushing to `main` runs the [publish workflow](.github/workflows/publish.yml). If the `plugin_version` in `gradle.properties` has not been released yet, it builds the plugin, publishes it to Modrinth and creates a GitHub release. Bump the version in `gradle.properties` (`plugin_version`) and `plugin.yml` to cut a new release.

## Contributing

Issues and pull requests are welcome.

## License

XP Bottling is licensed under the [GNU General Public License v3.0](LICENSE).
