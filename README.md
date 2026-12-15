# ZENX AUTO BRIDGER

A lightweight Fabric client mod project for Minecraft **1.21.11**.

## Current foundation
- Java 21 + Fabric Loader
- Press **G** to open/close the in-game menu
- Black and purple menu styling
- Individual ON/OFF switches for eight bridging profiles
- Enable All / Disable All controls
- Settings saved to `config/zenx_autobridger.json`
- GitHub Actions build workflow

## Build
The GitHub Actions workflow builds the project on pushes to `main` and manual runs. The JAR is uploaded as the `zenx-auto-bridger` artifact.

> The current commit establishes the project, menu, keybind, and saved settings. Bridging movement/placement routines are not implemented yet; each profile is currently a configurable setting.
