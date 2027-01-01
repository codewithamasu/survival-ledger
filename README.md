# Survival Ledger

Survival Ledger is a small Fabric mod that keeps a compact survival summary visible while you play.

## Features

- HUD with active-world playtime, deaths, and crafting actions.
- Press **H** to show or hide the HUD. Change the binding under **Options → Controls → Key Binds**.
- Use `/ledger` to print the current summary in chat.
- Statistics are stored per player and carried through death.

Crafting actions count each time a crafted result is taken from the result slot. They do not count individual items in the output stack.

## Technology Stack

- Minecraft 26.4.1
- Java 25
- Fabric Loader 0.20.1
- Fabric API 0.170.1+26.4.1
- Fabric Loom 1.20-SNAPSHOT
- Gradle Wrapper 9.9.4

The Minecraft, Loader, API, and Loom versions follow Fabric's official [26.4.1 example template](https://github.com/FabricMC/fabric-example-mod/tree/26.4.1).

## Development Setup

Install a Java 25 JDK and use an IDE with Gradle support. Import this repository as a Gradle project. The Gradle Wrapper downloads the configured Gradle distribution on its first run.

## Build

On macOS or Linux:

```sh
./gradlew build
```

On Windows:

```bat
gradlew.bat build
```

The built mod JAR is written to `build/libs/`.

## Install

Use Minecraft **26.4.1** with Fabric Loader **0.20.1 or newer** and Fabric API **0.170.1+26.4.1 or newer**. Copy `survival-ledger-1.0.0-alpha.1.jar` from `build/libs/` into the instance's `mods` directory.

## Project Status

This is an early alpha release. The build is verified; playtime pause behavior, HUD visibility, death tracking, and crafting-action counts should be checked in-game on the supported Minecraft version.
