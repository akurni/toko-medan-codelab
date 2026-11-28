package id.lumio.tokomedan.agent

import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerativeBackend
import com.google.firebase.ai.type.PublicPreviewAPI
// Hybrid types ship in firebase-ai-ondevice. If these two imports don't resolve,
// delete them and let Android Studio auto-import OnDeviceConfig / InferenceMode.
import com.google.firebase.ai.type.InferenceMode
import com.google.firebase.ai.type.OnDeviceConfig
import id.lumio.tokomedan.data.Order

/**
 * Step 2: Firebase AI Logic hybrid inference for a SINGLE-TURN task.
 * On-device (Gemini Nano) when available, cloud otherwise, from one GenerativeModel.
 * Note: on-device hybrid does not support chat or function calling, so the agent
 * itself uses the router in AgentRouter.kt instead.
 */
@OptIn(PublicPreviewAPI::class)
object HybridWriter {
    // TODO(Step 2): create a Firebase AI Logic GenerativeModel with
    //  onDeviceConfig = OnDeviceConfig(mode = InferenceMode.PREFER_ON_DEVICE)

    /** Returns the sentence and which side answered (ON_DEVICE or IN_CLOUD). */
    suspend fun friendlyStatus(order: Order): Pair<String, String> {
        // TODO(Step 2): generateContent(...), then return response.text to response.inferenceSource
        TODO("Step 2")
    }
}
