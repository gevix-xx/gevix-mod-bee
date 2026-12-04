# Gevix Mod (Fabric, Minecraft 1.21.4)

Type `gevix` in chat -> you get diamond armor + sword, pickaxe, axe, shovel, hoe.

## Build
1. Install JDK 21.
2. EASIEST: open this folder in IntelliJ IDEA (it sets up Gradle automatically), then run the Gradle task `build`.
   OR from a terminal, with Gradle installed:
       gradle wrapper --gradle-version 8.12
       ./gradlew build        (Windows: gradlew.bat build)
3. Your mod is at build/libs/gevix-mod-1.0.0.jar (not the -sources jar).

## Install
- Install Fabric Loader for 1.21.4 and put the Fabric API jar plus gevix-mod-1.0.0.jar in your mods folder.
- On a server, only the server needs the mod.
