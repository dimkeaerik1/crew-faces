# Workers and faces: enrol and identify

Keeps a small on-device gallery of workers: enrol someone once, then ask who is this for any photo.

## Decisions

**Everything runs on the device.** Clocks workers in at the site gate and gives the safety officer a roll of who is on site. A phone at the site gate should keep working when the network does not, and biometric images should not travel for a simple check.

**Liveness before the match.** A spoof should never get a similarity score to argue about.

**One thing per project.** `FaceGallery.get(context)` gives the SQLite-backed gallery. `enroll` runs the SDK's quality and duplicate checks, and `identify` does a 1:N search with liveness gating on. A hit has to clear the match limit, otherwise it is reported as no match.

**Thresholds live in one file.** `Policy.kt`, because the right numbers depend on your cameras: 0.78 for matching and 0.50 for liveness are where I started.

**Dust on the lens will quietly ruin your accuracy. Put a wipe on the cleaning checklist.**

## Setup

Grab `facerecognitionsdk.aar` from https://github.com/FaceOnLive/Face-Recognition-SDK-Android and drop it in `app/libs/`. Request a licence with your device's machine code (`FaceSdk.machineCode(context)`), then add `face.license=...` to `local.properties`. Import the project in Android Studio. It builds with compileSdk 34 and minSdk 24. Deploy to a phone, not an emulator. Enrol one person from a photo, then use *Who is this?* with a different photo of them.

## Credit and related

Uses the FaceOnLive Android SDK for detection, templates, liveness and the on-device gallery. SDK repo: https://github.com/FaceOnLive/Face-Recognition-SDK-Android

Want the document and the face checked together? That is what [idv-agent](https://github.com/faceonlive/idv-agent) is for.
