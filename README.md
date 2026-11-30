# FreeCAD Android Launcher

An Android launcher for starting the existing FreeCAD installation inside Debian under Termux on a rooted Android device. It uses Termux RUN_COMMAND and Termux:X11; it is not a native Android port of FreeCAD.

## Requirements
- Termux (F-Droid/GitHub build) with `allow-external-apps=true` in `~/.termux/termux.properties`
- Termux:API and Termux:X11
- Debian installed through proot-distro with FreeCAD available as `freecad`
- VirGL packages already installed in Termux

The launcher starts VirGL and Termux:X11 if needed, then launches FreeCAD in Debian. No SD-card formatting or data removal is performed.
