package com.example.kopring.chat.chat.dto

data class ChatRequestDto(
    val question: String,
    val isStreaming: Boolean,
    val model: String
) {
}