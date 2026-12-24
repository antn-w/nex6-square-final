# Square

Square is a minimal landscape PlayMemories Camera App for the Sony NEX-6. It
shows the live view through a transparent surface and masks the sides so the
visible image area is a centered 1:1 square. The focus button starts autofocus,
the shutter button takes a picture, and Menu/Delete exits.

The project targets Android API 10 and builds with Java 11 in GitHub Actions.
The `BaseActivity` and `CameraEx` sources are self-contained compatibility
shims, so building does not require the Sony SDK or OpenMemories Maven
artifacts. `CameraEx` delegates live camera work to Android's `Camera` API.

To build locally in an Android SDK environment, run `./gradlew assembleDebug`.
The APK is written to `app/build/outputs/apk/debug/app-debug.apk`.
