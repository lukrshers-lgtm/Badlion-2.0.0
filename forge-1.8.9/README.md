# Badlion Forge 1.8.9 adapter

This directory is an isolated Forge 1.8.9 target. The original standalone client at the repository root is left unchanged.

## Requirements

- Java 8
- The repository's Gradle wrapper (Gradle 4.10.3)
- Internet access for the ForgeGradle/Minecraft setup on the first build

## Build on Windows

From the repository root:

```bat
gradlew.bat -p forge-1.8.9 setupDecompWorkspace
gradlew.bat -p forge-1.8.9 build
```

The resulting mod jar is written to `forge-1.8.9/build/libs/`.

## Current migration state

The Forge module currently establishes the Forge mod entry point, client tick/keybinding lifecycle, and an initial non-pausing menu screen opened with Right Shift. It is a migration foundation, not yet a complete port of the standalone client.

The original client uses a custom tweaker/transformer and bundled Minecraft classes. Those pieces must be replaced with Forge events, client hooks, and compatible 1.8.9 APIs. Features are being migrated in small groups so the Forge build remains testable.
