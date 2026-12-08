# Building But Better

Minecraft 1.21.1 mod port with Fabric and NeoForge platform modules.

## NeoForge build

Requirements:
- JDK 21
- Gradle wrapper included in this repository

Build the NeoForge jar:

```bash
./gradlew :neoforge:build
```

The NeoForge artifact is written to `neoforge/build/libs/`.

## Runtime dependencies

The NeoForge module uses:
- NeoForge 21.1.x
- Architectury API 13.0.8+
- MidnightLib, Moonlight Lib, and Every Compat (included by the NeoForge Gradle module)

## Compatibility

- **Every Compat:** native Building But Better module is retained.
- **Moonlight Lib:** retained as the library/API used by Every Compat.
- **Create:** optional compatibility is retained through the Create block tags under `common/src/main/resources/data/create/`. Create itself is not bundled and is not required to launch Building But Better.

## Notes

The `neoforge/1.21.1` branch is based on the upstream authors' Architectury 1.21.1 port, with NeoForge metadata and CI adjustments. The original repository branches are unchanged.
