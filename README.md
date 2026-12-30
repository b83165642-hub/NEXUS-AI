# NEXUS AI

Android voice-assistant starter for Android phones.

## Initial foundation
- Russian-first black-and-white interface
- Voice input via Android speech recognition
- Starter conversation screen
- GitHub Actions workflow to build and upload a debug APK

**Important:** this is an early foundation, not yet a complete AI assistant. AI-generated answers, persistent chat history, account login, and configurable voices still need implementation. The current voice screen confirms recognized speech but does not send it to an AI model.

## Build
Run `gradle assembleDebug`, or use the GitHub Actions workflow. The APK is uploaded as a workflow artifact.
