# Carrom Star (web game + Android wrapper)

## Get the APK (no Android Studio needed)
1. Create a GitHub repo, upload everything in this folder, push to `main`.
2. GitHub -> Actions -> "Build APK" -> when green, download artifact `CarromStar-debug-apk`.
3. Install the APK on your phone.
NOT VERIFIED: I could not run this build here. If the workflow fails, send me the log text.

## Ads (Unity, rewarded only)
Game ID 800452634, placement BP_Rewarded_Android (from your STEP 0), TEST_MODE = true in
`android-plugin/AdsBridgePlugin.java`. Set TEST_MODE=false only for the release build.
Rewards are given only on COMPLETED. Limits: 60 s cooldown, 10 per day (in www/index.html).
Check the placement ID in the Unity dashboard; earnings need a real build on Play, not the web page.
In a browser the game shows a simulated "Test ad".

## Supabase (online leaderboard)
Run supabase.sql, then fill SUPABASE_URL and SUPABASE_KEY in www/index.html.
Only the leaderboard score upload is wired. Auth, rooms and live online matches are not built.

## Release
For Play Store you need a signed release AAB (keystore) - ask me for that workflow once the debug APK works.
