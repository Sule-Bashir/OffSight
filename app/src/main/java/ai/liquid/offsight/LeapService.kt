package ai.liquid.offsight

import android.content.Context
import ai.leap.LeapClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class LeapService(private val context: Context) {
    
    suspend fun initializeModel(): Boolean {
        return withContext(Dispatchers.IO) {
            try {
                // Load the LFM2-VL model from assets
                LeapClient.loadModelFromAssets(context, "LFM2-VL-450M_8da4w.bundle")
                true // Success
            } catch (e: Exception) {
                e.printStackTrace()
                false // Failure
            }
        }
    }

    suspend fun analyzeImage(prompt: String): String {
        return withContext(Dispatchers.IO) {
            try {
                val conversation = LeapClient.createConversation()
                val response = conversation.generateResponse(prompt)
                response.text
            } catch (e: Exception) {
                "Error: ${e.message}"
            }
        }
    }
}
