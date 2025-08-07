package com.example.kopring.chat.thread.service

import com.example.kopring.chat.thread.entity.ThreadEntity
import com.example.kopring.chat.thread.repository.ThreadRepository
import org.springframework.stereotype.Service

@Service
class ThreadService(private val threadRepository: ThreadRepository) {

    private val threadReloadMinute: Long = 30

    fun getCompanionThread(userId: Long): ThreadEntity {
        val lastThread = threadRepository.findFirstByUserIdOrderByUpdatedAtDesc(userId)

        if (lastThread == null || lastThread!!.isUpdatedBefore(threadReloadMinute)) {
            val savedThread = threadRepository.save(ThreadEntity.create(userId))

            return savedThread
        }

        return lastThread!!
    }
}