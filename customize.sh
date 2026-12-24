#!/system/bin/sh
SKIPUNZIP=1
ui_print "Liquid Glass KernelSU scaffold"
ui_print "This package does not modify Samsung Keyguard or SystemUI files."
if [ ! -f "$MODPATH/module.prop" ]; then abort "Invalid module package"; fi
ui_print "Install the LSPosed APK separately and enable its System UI scope."
