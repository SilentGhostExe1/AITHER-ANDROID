package com.aithergroup.aither.domain.model

data class ModelCapabilities(
    val modelId: String,
    val supportsFileReading: Boolean = false,
    val supportsFileCreation: Boolean = false,
    val supportsZipCreation: Boolean = false,
    val supportsVoice: Boolean = false,
    val supportsImages: Boolean = false,
    val supportedInputFormats: Set<String> = emptySet(),
    val supportedOutputFormats: Set<String> = emptySet()
)
