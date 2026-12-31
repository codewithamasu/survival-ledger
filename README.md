# Survival Ledger

Survival Ledger is a Minecraft Java Edition mod built with Fabric. This repository contains the initial project scaffold; no gameplay or statistics features have been added yet.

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

## Project Status

The common and client Fabric entrypoints are registered and intentionally empty. The Gradle build has been validated; the project is ready for feature development.
