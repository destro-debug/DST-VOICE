# DST

Native Android voice-chat app foundation for convoy communication.

## Current status

This is the initial Android project scaffold. It currently contains a simple home screen and a GitHub Actions workflow that builds a debug APK.

## Build

Push to the `main` branch or manually run **Build DST Android APK** from the repository's Actions tab.

When the workflow succeeds, download the `DST-debug-apk` artifact from that workflow run.

## Important

- Do not commit LiveKit API secrets, Cloudflare secrets, signing keys, or access tokens.
- Voice rooms, approval, microphone controls, background audio, and the floating dock are not implemented yet.
