# OLDHACFARD AI EXECUTOR

Android Luau development studio by oldhacfard.

Initial foundation: Kotlin Android app + C++20/JNI + embedded Luau VM for local isolated tests. This is not an exploit executor and does not inject into Roblox. Roblox APIs such as game/workspace/Instance are not present in the local VM. Export scripts and test them in Roblox Studio or an authorized in-experience harness.

Build: JDK 17, Android SDK 35, NDK 27.2.12479018, CMake 3.22.1+. Run `gradle :app:assembleDebug`.
