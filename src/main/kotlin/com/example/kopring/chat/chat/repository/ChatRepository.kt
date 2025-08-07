package com.example.kopring.chat.chat.repository

import com.example.kopring.chat.chat.entity.ChatEntity
import org.springframework.data.jpa.repository.JpaRepository

interface ChatRepository: JpaRepository<ChatEntity, Long> {
}