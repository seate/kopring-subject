package com.example.kopring.chat.thread.repository

import com.example.kopring.chat.thread.entity.ThreadEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ThreadRepository: JpaRepository<ThreadEntity, Long> {

    fun findFirstByUserIdOrderByUpdatedAtDesc(userId: Long): ThreadEntity?
}