# Toko Medan Assistant: Hybrid On-Device Agent codelab (DevFest Medan 2026)

Companion code for the codelab "Build a Hybrid On-Device Agent for Android".

| Folder | Use it for |
| --- | --- |
| `starter/` | Attendees open this. It builds and runs; the steps are marked `TODO(Step N)`. |
| `final/` | The finished app, all steps done. Use it to check your work or to demo. |

## Run it

1. Open `starter/` (or `final/`) in Android Studio and let Gradle sync. Accept any suggested AGP, Kotlin or Compose upgrades.
2. In the Firebase console, create a project and add an Android app with package `id.lumio.tokomedan`.
3. Download `google-services.json` into `app/`.
4. Go to **AI Services > AI Logic**, click **Get started**, and choose the **Gemini Developer API**.
5. Run the app once. Copy the App Check debug token from Logcat (filter `DebugAppCheckProvider`) into **App Check > Apps > Manage debug tokens**.
6. Try: "What did I order recently?", "Is A123 here yet?", "Cancel B456".

The chip in the top bar shows which engine answered: **Cloud · Gemini** on most phones. **On-device · Gemini Nano 4** appears only on a supported phone (e.g. Pixel 11, Galaxy Z Fold8/Flip8) enrolled in the AICore Developer Preview.

## Where each step lives

| Step | File |
| --- | --- |
| 1 Tools | `data/OrderRepository.kt`, `agent/OrderTools.kt` |
| 2 Hybrid single-turn | `agent/HybridWriter.kt` ("Step 2: hybrid demo" button) |
| 3 Tool declarations | `agent/CloudAgentEngine.kt` |
| 4 Agent loop + router | `agent/CloudAgentEngine.kt`, `agent/OnDeviceAgentEngine.kt`, `agent/AgentRouter.kt`, `ui/ChatViewModel.kt` |
| 5 Guardrails | `agent/OrderTools.kt` (`validId`, `pendingCancel`), `AgentRouter.kt` (`FallbackEngine`) |

## Notes

- This code has not been compiled yet. Build it once on a real device before the workshop.
- ML Kit function calling, Firebase hybrid inference and `firebase-ai-ondevice` are preview/experimental APIs. If an import doesn't resolve, delete it and let Android Studio auto-import the class. The likeliest case is `OnDeviceConfig` / `InferenceMode` in `HybridWriter.kt`.
- Firebase AI Logic and ML Kit share class names (`GenerativeModel`, `FunctionDeclaration`, `content`, ...). Keep cloud code and on-device code in separate files, as here.
- The App Check debug provider is for workshops only. Use Play Integrity in production.
- `google-services.json` is git-ignored. Each attendee uses their own Firebase project.
