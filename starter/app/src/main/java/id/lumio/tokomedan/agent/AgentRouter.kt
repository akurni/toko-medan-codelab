package id.lumio.tokomedan.agent

import android.util.Log
import com.google.mlkit.genai.common.FeatureStatus
import com.google.mlkit.genai.prompt.Generation
import com.google.mlkit.genai.prompt.ModelPreference
import com.google.mlkit.genai.prompt.ModelReleaseStage
import com.google.mlkit.genai.prompt.generationConfig
import com.google.mlkit.genai.prompt.modelConfig

/** Step 4d: on-device when Gemini Nano 4 is ready, cloud otherwise. */
object AgentRouter {
    suspend fun create(): AgentEngine {
        // TODO(Step 4d): if Gemini Nano 4 Fast checkStatus() == AVAILABLE, return
        //  FallbackEngine(OnDeviceAgentEngine(nano), CloudAgentEngine()); otherwise the cloud engine.
        return CloudAgentEngine()
    }
}

/**
 * Step 5c: if the on-device engine fails (BUSY, quota, ...), retry in the cloud.
 * History is not carried across engines; fine for a workshop.
 */
class FallbackEngine(
    private val primary: AgentEngine,
    private val backup: AgentEngine,
) : AgentEngine {
    override var label = primary.label
        private set

    override suspend fun send(message: String): String = try {
        primary.send(message)
    } catch (e: Exception) {
        Log.w("Agent", "On-device failed, using cloud", e)
        label = backup.label
        backup.send(message)
    }
}
