package id.lumio.tokomedan.agent

// ML Kit GenAI only in this file: Firebase uses the same class names.
import com.google.mlkit.genai.common.FunctionArgValue
import com.google.mlkit.genai.prompt.Content
import com.google.mlkit.genai.prompt.FunctionCallPart
import com.google.mlkit.genai.prompt.FunctionResponsePart
import com.google.mlkit.genai.prompt.GenerateContentRequest
import com.google.mlkit.genai.prompt.GenerativeModel
import com.google.mlkit.genai.prompt.TextPart
import com.google.mlkit.genai.prompt.content
import com.google.mlkit.genai.schema.tools.FunctionDeclaration
import com.google.mlkit.genai.schema.tools.FunctionSchema
import com.google.mlkit.genai.schema.tools.FunctionType

/**
 * Step 4c: the same agent loop on Gemini Nano 4 with ML Kit function calling.
 * Requires a supported phone + AICore Developer Preview enrollment.
 */
class OnDeviceAgentEngine(
    private val model: GenerativeModel,  // from Generation.getClient(), see AgentRouter
    private val maxTurns: Int = 5,
) : AgentEngine {
    override val label = "On-device · Gemini Nano 4"

    private fun orderIdParam(description: String) = FunctionSchema(
        type = FunctionType.OBJECT,
        properties = mapOf(
            "order_id" to FunctionSchema(type = FunctionType.STRING, description = description)
        ),
        required = listOf("order_id")
    )

    private val tools = listOf(
        FunctionDeclaration(
            name = OrderTools.GET_ORDER,
            description = "Get the status and delivery time of one order.",
            parameters = orderIdParam("The order ID, for example A123.")
        ),
        FunctionDeclaration(
            name = OrderTools.LIST_ORDERS,
            description = "List the customer's recent orders with their status.",
            parameters = FunctionSchema(type = FunctionType.OBJECT, properties = emptyMap())
        ),
        FunctionDeclaration(
            name = OrderTools.CANCEL_ORDER,
            description = "Cancel an order that has not been delivered yet.",
            parameters = orderIdParam("The order ID to cancel.")
        ),
    )

    private val history = mutableListOf<Content>()

    override suspend fun send(message: String): String {
        // TODO(Step 4c): add the user turn to history, call generateContent with setTools(tools),
        //  run functionCalls, append FunctionCallPart (MODEL) + FunctionResponsePart (USER), loop.
        TODO("Step 4c")
    }
}
