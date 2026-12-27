# DungeonGen

A libGDX desktop game.

- `core/` - game code
- `desktop/` - desktop launcher (LWJGL3)
- `assets/` - images, sounds, fonts; load with `Gdx.files.internal("...")`

Requires JDK 23. To use another JDK, change `jdkVersion` in `gradle.properties`.

| Command | Result |
| --- | --- |
| `.\gradlew.bat desktop:run` | Runs the game |
| `.\gradlew.bat desktop:dist` | Builds a runnable jar in `desktop/build/libs/` (needs Java 17+) |
