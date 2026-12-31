# AGENTS.md

## Project Overview

Survival Ledger is a Minecraft Java Edition mod built with Fabric. The project is initialized for Minecraft 26.4.1; gameplay and statistics features have not been implemented yet.

## Technology Stack

- Java 25
- Minecraft 26.4.1
- Fabric Loader and Fabric API
- Fabric Loom
- Gradle Wrapper

## Development Principles

1. Follow official Fabric documentation and APIs.
2. Use the Minecraft and Java versions configured in the project.
3. Keep implementations simple and maintainable.
4. Avoid unnecessary abstractions and dependencies.
5. Keep client-only functionality in the client source set.
6. Preserve existing project conventions and avoid unrelated changes.

## Architecture Guidelines

- Put shared mod initialization and logic in the main source set.
- Put client-only functionality in the client source set.
- If survival statistics features are added, keep tracking, event integration, configuration, and storage responsibilities separate without adding abstractions before they are needed.

## Coding Guidelines

- Use meaningful class and method names and follow Java conventions.
- Prefer immutable data where practical.
- Handle file I/O errors appropriately.
- Avoid static mutable state unless justified.
- Document non-obvious implementation decisions.

## Validation

- Run the relevant Gradle task for changes that affect the build or code.
- Review changed files before finishing.
- Report any unverified runtime behavior.
- Do not claim validation passed unless the command completed successfully.

## AI Working Rules

- Inspect the repository before modifying files.
- Implement only the requested scope and explain substantial implementation choices.
- Do not silently change architecture, versions, or dependencies.
- Preserve existing user work and report changed files and important decisions.
- Ask for clarification when requirements are ambiguous.
