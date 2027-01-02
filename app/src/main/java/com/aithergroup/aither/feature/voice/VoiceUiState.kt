package com.aithergroup.aither.feature.voice

enum class VoiceStatus {
    IDLE,
    CONNECTING,
    LISTENING,
    THINKING,
    SPEAKING,
    ERROR
}

data class VoiceUiState(
    val status: VoiceStatus = VoiceStatus.IDLE,
    val isMicrophoneMuted: Boolean = false,
    val transcript: String = "",
    val activeModel: String = "NEXORA ONE",
    val errorMessage: String? = null
)
