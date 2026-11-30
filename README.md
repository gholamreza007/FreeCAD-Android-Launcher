# FreeCAD Android Launcher

An Android launcher for starting the existing FreeCAD installation inside Debian under Termux on an Android device. This is a launcher, **not a native Android port** of FreeCAD.

## Requirements

- Termux (the GitHub/F-Droid build) with `allow-external-apps=true` in `~/.termux/termux.properties`
- Termux:X11 installed
- Debian installed through `proot-distro`, with the `freecad` command available
- VirGL installed and working in Termux

## One-time setup

1. In Termux, edit `~/.termux/termux.properties` and set:
   ```properties
allow-external-apps=true
```
2. Reload Termux settings (or force-stop and reopen Termux).
3. In Android Settings, open **FreeCAD → App permissions → Additional permissions** and grant **Run commands in Termux environment**.
4. Confirm Termux:X11 is installed and Debian can launch FreeCAD with your existing VirGL setup.

## Use

Tap the **FreeCAD** icon in the Android app drawer. The launcher asks Termux to start the VirGL server and Termux:X11 if they are not already running, then starts FreeCAD in Debian.

The launcher does not format, repartition, or delete anything on the SD card.

## Build

GitHub Actions builds a debug APK on pushes to `main` and on manual workflow dispatch. Download it from the workflow run's **Artifacts** section.

## Icon

The launcher uses the FreeCAD application symbol from the official FreeCAD source tree (`src/Gui/Icons/freecad.svg`). FreeCAD is a separate project; this launcher is not an official FreeCAD Android application.
