package ai.liquid.offsight

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var leapService: LeapService
    private lateinit var statusText: TextView
    private lateinit var simulateBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        statusText = findViewById(R.id.status_text)
        simulateBtn = findViewById(R.id.simulate_btn)
        leapService = LeapService(this)

        // Initialize the model
        CoroutineScope(Dispatchers.Main).launch {
            statusText.text = "Loading LFM2-VL model..."
            val success = leapService.initializeModel()
            if (success) {
                statusText.text = "✓ LFM2-VL Model Loaded! Ready for vision AI."
            } else {
                statusText.text = "Model load failed. Running in demo mode."
            }
        }

        simulateBtn.setOnClickListener {
            CoroutineScope(Dispatchers.Main).launch {
                statusText.text = "🔍 Analyzing with LFM2-VL..."
                // Test the LEAP integration with a vision prompt
                val response = leapService.analyzeImage("Describe this image in detail. What can you see?")
                statusText.text = "🤖 AI Response: $response"
            }
        }
    }
}
