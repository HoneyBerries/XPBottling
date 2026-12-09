# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project

XP Bottling is a Paper/Folia/Purpur plugin (Minecraft 26.3, Java 25). Right-clicking an enchanting table with a glass bottle costs XP (default 7, configurable) and gives an experience bottle. It has one command, `/xpbottling reload`, and two permissions: `xpbottling.use` (everyone) and `xpbottling.reload` (op). Single Gradle project, one class: `me.honeyberries.xpbottling.XPBottling` (plugin + listener). No tests, no linter.

## Commands

- Build: `./gradlew build` → `build/libs/xp-bottling-<version>.jar`. Gradle Kotlin DSL with the wrapper (JDK 25 toolchain). No shading: the plugin has no runtime dependencies, so the jar is plain. The version comes from `plugin_version` in `gradle.properties`.
- `./gradlew runServer` starts a local Paper 26.3 server (run-paper plugin); you can also test by dropping the jar into a Paper server's `plugins/` folder.

## Notes

- `plugin.yml` is processed with Gradle `expand` (`processResources`), but its `version` and `api-version` are set by hand. Keep its version in sync with `plugin_version` in `gradle.properties`.
- The XP cost comes from `config.yml` (`xp-cost`, `consume-bottle`, read by `loadSettings()` on enable and on `/xpbottling reload`). The XP check uses `calculateTotalExperiencePoints()`, not `getTotalExperience()`, which is not reduced when XP is spent.
- `/xpbottling reload` is registered with Paper's Brigadier lifecycle API (`LifecycleEvents.COMMANDS`) in `onEnable`, not in `plugin.yml`; only its permission is declared there.

## Releases

Pushing to `main` triggers `.github/workflows/publish.yml`. It reads `plugin_version` from `gradle.properties`, skips if a GitHub release `v<version>` already exists, otherwise publishes to Modrinth (project `Tb1HV98q`, slug `xp-bottling`) with `Kir-Antipov/mc-publish@v3`, then creates the GitHub release. Bump the version in **both** `gradle.properties` (`plugin_version`) and `plugin.yml` to release. The Modrinth step needs a `MODRINTH_TOKEN` repo secret; without it the action only warns and Modrinth is silently skipped. Licensed GPL-3.0.
