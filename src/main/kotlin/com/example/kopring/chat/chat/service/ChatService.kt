package com.example.kopring.chat.chat.service

import com.example.kopring.ai.service.AIService
import com.example.kopring.chat.chat.entity.ChatEntity
import com.example.kopring.chat.chat.repository.ChatRepository
import com.example.kopring.chat.thread.service.ThreadService
import org.springframework.stereotype.Service

@Service
class ChatService(
    private val chatRepository: ChatRepository,
    private val threadService: ThreadService,
    private val aIService: AIService
) {

    fun request(userId: Long, question: String, model: String, isStreaming: Boolean): ChatEntity {
        val companionThread = threadService.getCompanionThread(userId)

        val beforeChats = companionThread.chats.stream()
            .map { chat: ChatEntity -> chat.question + chat.answer }
            .toString()

        // 구조화 생략
        val answer = aIService.request("$beforeChats, $question", model, isStreaming)

        val newChat: ChatEntity = ChatEntity.create(question, answer, companionThread)


        return chatRepository.save(newChat)
    }


}