# Little Lemon Android Capstone
Native Kotlin / Jetpack Compose application. Open this folder in Android Studio with JDK 17, Android SDK 34 and internet access for Gradle dependencies. Gradle 8.7, AGP 8.5.2, Kotlin 1.9.24. The bundled legacy wrapper launcher is configured to download Gradle 8.7; regenerate with `gradle wrapper --gradle-version 8.7` if necessary using a local Gradle 8.7 installation.

## Build on Windows
Set Gradle JDK to 17 (not Java 8). In PowerShell set JAVA_HOME to your JDK 17 directory, prepend its bin directory to PATH, then run ` .\gradlew.bat assembleDebug --stacktrace`. Start an emulator and run ` .\gradlew.bat installDebug` or use Android Studio Run. Android Studio generates local.properties for your SDK.

## Design and behavior
See design/Home_Wireframe.jpg. Original programmatically drawn wireframe and substitute logo/profile/hero illustrations are included; replace with official course assets if required. The wireframe was not exported from Figma; import it or recreate the layout in Figma and export JPG if required by your rubric. The menu endpoint is a conventional Meta course endpoint, not verified in this environment. It is configurable in MenuDatabase.kt. Menu images are loaded from the returned URLs. Room caches successful responses and preserves the last successful menu on failure. First launch offline shows a retry message. SharedPreferences stores only local profile details; this is not server authentication. Logout clears profile preferences and removes Home/Profile from navigation history.

## Manual acceptance tests (not executed here)
1. Fresh install: Onboarding appears. Empty fields and invalid email are rejected.
2. Register with valid names and email; Home opens. Check hero, search, category chips and menu rows after network fetch.
3. Tap profile icon; verify all three saved values. Press Android Back; Home returns.
4. Force stop and relaunch; Home opens and Profile retains values.
5. After successful fetch, disable network and relaunch; cached menu remains visible.
6. Log out; Onboarding opens with blank fields. Back must not expose the old profile. Relaunch and verify onboarding.
7. Verify search and category filters separately and together.

## Submission
Commit the complete project including design/Home_Wireframe.jpg to your own GitHub repository. Do not commit local.properties or build outputs. Use your repository URL in Coursera. No repository has been published by this package.

## Limitations and improvements
No Android SDK/emulator or dependency resolution was available for build verification here. Test on your machine before submitting. Possible improvements: accessibility testing, official branding, image caching for offline use, automated UI tests, and secure backend authentication if accounts are needed.
