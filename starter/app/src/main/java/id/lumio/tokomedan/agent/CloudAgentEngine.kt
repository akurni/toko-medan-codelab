package id.lumio.tokomedan.agent

// Firebase AI Logic only in this file: ML Kit uses the same class names.
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.FunctionDeclaration
import com.google.firebase.ai.type.FunctionResponsePart
import com.google.firebase.ai.type.GenerativeBackend
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.Tool
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.jsonPrimitive

/** Step 3: declare get_order_status, list_recent_orders and cancel_order here. */
private val orderToolDeclarations: List<FunctionDeclaration> = emptyList()  // TODO(Step 3)

// TODO(Step 3): add temperature = 0f, a system instruction and the tools.
val cloudAgentModel: GenerativeModel = Firebase.ai(backend = GenerativeBackend.googleAI())
    .generativeModel(modelName = "gemini-3.5-flash-lite")

/** Step 4b: the agent loop on Gemini in the cloud. Firebase's chat keeps the history. */
class CloudAgentEngine(
    model: GenerativeModel = cloudAgentModel,
    private val maxTurns: Int = 5,
) : AgentEngine {
    override val label = "Cloud · Gemini"
    private val chat = model.startChat()

    override suspend fun send(message: String): String {
        // TODO(Step 4b): sendMessage, run each functionCall with OrderTools.execute,
        //  send FunctionResponseParts back, stop when there are no calls or after maxTurns.
        return chat.sendMessage(message).text.orEmpty()
    }
}
