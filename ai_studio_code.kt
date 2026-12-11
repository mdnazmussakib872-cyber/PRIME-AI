package com.example.config

import com.example.BuildConfig

object OpenRouterConfig {
    const val BASE_URL = "https://openrouter.ai/api/v1/"
    const val CHAT_COMPLETIONS_PATH = "chat/completions"
    const val FULL_ENDPOINT_URL = "https://openrouter.ai/api/v1/chat/completions"
    const val MODEL_ID = "openrouter/free"
    const val PLACEHOLDER_API_KEY = "YOUR_OPENROUTER_API_KEY_HERE"

    val apiKey: String
        get() = BuildConfig.OPENROUTER_API_KEY.trim().ifEmpty { PLACEHOLDER_API_KEY }

    fun isApiKeyConfigured(): Boolean {
        val current = apiKey
        return current.isNotBlank() && current != PLACEHOLDER_API_KEY
    }
}