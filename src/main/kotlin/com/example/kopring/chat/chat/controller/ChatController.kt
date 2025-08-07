package com.example.kopring.chat.chat.controller

import com.example.kopring.chat.chat.dto.ChatRequestDto
import com.example.kopring.chat.chat.entity.ChatEntity
import com.example.kopring.chat.chat.service.ChatService
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.web.bind.annotation.RestController

@RestController("/chat")
class ChatController(val chatService: ChatService) {

    @PostMapping
    fun createChat(
        @RequestBody chatRequestDto: ChatRequestDto,
        @RequestHeader("X-USER-ID") userId: Long
    ): String {
        return chatService.request(
            userId,
            chatRequestDto.question,
            chatRequestDto.model,
            chatRequestDto.isStreaming
        ).answer
    }
}