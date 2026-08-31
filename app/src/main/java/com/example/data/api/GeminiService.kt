package com.example.data.api

import android.util.Log
import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

object GeminiService {
    private const val TAG = "GeminiService"
    private const val MODEL_NAME = "gemini-3.5-flash"
    private const val BASE_URL = "https://generativelanguage.googleapis.com/v1beta/models"

    private val client = OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    suspend fun analyzeDrugInteractions(
        medicationList: List<String>,
        patientContext: String = ""
    ): String = withContext(Dispatchers.IO) {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isBlank() || apiKey == "MY_GEMINI_API_KEY") {
            return@withContext "API key not configured in Secrets panel. Using local clinical rules engine."
        }

        val prompt = """
            You are a clinical pharmacologist and prescription safety expert.
            Analyze the following list of medications for drug-drug interactions, food/beverage interactions, contraindications, and clinical risks:
            Medications: ${medicationList.joinToString(", ")}
            ${if (patientContext.isNotBlank()) "Patient Notes / Conditions: $patientContext" else ""}

            Provide a clear, structured clinical breakdown:
            1. ⚠️ **Overall Risk Level**: (MAJOR HAZARD / MODERATE RISK / MINOR ADVISORY / SAFE)
            2. 🔬 **Key Drug-Drug Interactions**: For each pair, describe the clinical mechanism (e.g. CYP inhibition, additive toxicity, QT prolongation) and potential adverse outcomes.
            3. 🥗 **Food, Beverage & Alcohol Cautions**: Specific dietary interactions (e.g., grapefruit, high-potassium foods, dairy, alcohol).
            4. 📋 **Actionable Patient & Pharmacist Guidance**: Timing separation, dose monitoring, key red-flag symptoms to watch for.
            5. 💡 **Safer Substitutes / Alternatives**: If high risk exists, suggest therapeutic alternatives to discuss with a physician.
            
            Keep the tone professional, objective, concise, and structured with bullet points.
        """.trimIndent()

        callGemini(prompt, apiKey)
    }

    suspend fun recommendStockoutAlternatives(
        medicationName: String,
        dosageForm: String,
        reason: String
    ): String = withContext(Dispatchers.IO) {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isBlank() || apiKey == "MY_GEMINI_API_KEY") {
            return@withContext "API key not configured in Secrets panel."
        }

        val prompt = """
            You are an emergency pharmacy supply consultant.
            The patient is experiencing a pharmacy stockout for:
            - Medication: $medicationName ($dosageForm)
            - Shortage Context: $reason

            Provide a comprehensive, medically accurate guide for alternative strategies:
            1. 🔄 **Direct Bioequivalent Generics**: (Exact same active moiety and dosage equivalents).
            2. 💊 **Same-Class Therapeutic Alternatives**: (Same pharmacological class with similar efficacy/safety profile).
            3. ⚖️ **Dosage & Formulation Conversions**: (e.g., if pediatric suspension is unavailable, can tablets be crushed or compounded? If 20mg is out, can two 10mg be used?).
            4. 🩺 **Questions for the Prescribing Doctor or Pharmacist**: Key prescription adjustments to request immediately.
            5. ⚠️ **Crucial Safety Warnings**: Incompatibilities or titration concerns during drug switches.
        """.trimIndent()

        callGemini(prompt, apiKey)
    }

    suspend fun parsePrescriptionText(
        rawText: String
    ): String = withContext(Dispatchers.IO) {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isBlank() || apiKey == "MY_GEMINI_API_KEY") {
            return@withContext "API key not configured in Secrets panel."
        }

        val prompt = """
            You are an automated medical prescription scanner and NLP parser.
            Extract and organize the prescription details from this text:
            "$rawText"

            Format the output clearly:
            - **Medication Name(s)**: [Generic & Brand]
            - **Strength & Form**: [e.g. 500mg Capsule]
            - **Sig / Instructions**: [e.g. Take 1 tablet twice daily with food for 10 days]
            - **Prescriber / Clinic**: [If mentioned]
            - **Refill Count**: [If mentioned]
            - **Clinical Purpose**: [Common indication]
            - **Initial Safety Note**: [Key warning]
        """.trimIndent()

        callGemini(prompt, apiKey)
    }

    private fun callGemini(prompt: String, apiKey: String): String {
        return try {
            val url = "$BASE_URL/$MODEL_NAME:generateContent?key=$apiKey"

            val jsonBody = JSONObject().apply {
                val contents = JSONArray().apply {
                    val contentObj = JSONObject().apply {
                        val parts = JSONArray().apply {
                            put(JSONObject().apply { put("text", prompt) })
                        }
                        put("parts", parts)
                    }
                    put(contentObj)
                }
                put("contents", contents)
            }

            val request = Request.Builder()
                .url(url)
                .post(jsonBody.toString().toRequestBody("application/json".toMediaType()))
                .build()

            val response = client.newCall(request).execute()
            val responseBody = response.body?.string()

            if (!response.isSuccessful || responseBody == null) {
                Log.e(TAG, "Gemini API error code: ${response.code}, body: $responseBody")
                return "AI consultation unavailable (Error code ${response.code})."
            }

            val jsonResponse = JSONObject(responseBody)
            val candidates = jsonResponse.optJSONArray("candidates")
            val firstCandidate = candidates?.optJSONObject(0)
            val content = firstCandidate?.optJSONObject("content")
            val parts = content?.optJSONArray("parts")
            val text = parts?.optJSONObject(0)?.optString("text")

            text ?: "No clinical insights returned by the AI model."
        } catch (e: Exception) {
            Log.e(TAG, "Failed Gemini call", e)
            "Error contacting AI service: ${e.localizedMessage ?: "Unknown error"}"
        }
    }
}
