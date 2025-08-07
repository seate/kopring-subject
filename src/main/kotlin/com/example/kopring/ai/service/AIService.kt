package com.example.kopring.ai.service

import com.example.kopring.ai.util.AIRequester
import com.example.kopring.chat.chat.service.ChatService
import com.example.kopring.chat.thread.service.ThreadService
import org.springframework.stereotype.Service

@Service
class AIService(
    private val aiRequesters: Map<String, AIRequester>,
    private val threadService: ThreadService
) {

    // aiRequester들을 추가하더라도 대응할 수 있도록 작성
    fun request(question: String, model: String, isStreaming: Boolean): String {
        val requester = aiRequesters[model] ?: throw IllegalArgumentException("Unknown model $model")

        return requester.request(question)
    }


}