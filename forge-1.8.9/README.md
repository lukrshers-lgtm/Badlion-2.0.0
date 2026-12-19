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

## Current Forge-native features

- Right Shift opens the Badlion-styled module panel.
- FPS counter (toggle in the panel).
- Player XYZ coordinates and facing direction (toggle in the panel).
- Left/right clicks-per-second counters (toggle in the panel).
- WASD, Space, and mouse-button keystrokes display (toggle in the panel).
- HUD toggles are saved in `config/badlionforge.cfg`.

The HUD uses Forge's overlay and mouse events. It does not depend on the standalone client's tweaker, transformer, or custom event bus.

## Migration status

This is an incremental port, not yet a complete recreation of the standalone client. The original standalone client at the repository root remains unchanged. The original GUI framework, profiles, cosmetics, account services, and remaining modules still need to be migrated into Forge-compatible code. Original resources will be added selectively as their consuming UI/features are ported; the standalone Minecraft asset tree and bundled OptiFine jar are not copied wholesale into the Forge mod.

A GitHub Actions build runs on pushes and pull requests to the `forge-1.8.9` branch using Java 8 and Gradle 4.10.3.
