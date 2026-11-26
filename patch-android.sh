#!/usr/bin/env bash
# Run after `npx cap add android`. Copies the Unity Ads plugin, registers it, adds the dependency + permissions.
set -e
A=android/app
mkdir -p $A/src/main/java/com/carromstar
cp android-plugin/AdsBridgePlugin.java $A/src/main/java/com/carromstar/
# register plugin in MainActivity
cat > $A/src/main/java/com/carromstar/MainActivity.java <<'JAVA'
package com.carromstar;
import android.os.Bundle;
import com.getcapacitor.BridgeActivity;
public class MainActivity extends BridgeActivity {
    @Override public void onCreate(Bundle b) { registerPlugin(AdsBridgePlugin.class); super.onCreate(b); }
}
JAVA
# Unity Ads dependency (latest stable 4.x - bump if needed)
grep -q unity-ads $A/build.gradle || sed -i '/^dependencies {/a\    implementation "com.unity3d.ads:unity-ads:4.12.2"' $A/build.gradle
grep -q ACCESS_NETWORK_STATE $A/src/main/AndroidManifest.xml || sed -i 's#<uses-permission android:name="android.permission.INTERNET" />#<uses-permission android:name="android.permission.INTERNET" />\n    <uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />#' $A/src/main/AndroidManifest.xml
# portrait only
sed -i 's#<activity#<activity android:screenOrientation="portrait"#' $A/src/main/AndroidManifest.xml
