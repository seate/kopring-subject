package com.example.kopring.chat.chat.entity

import com.example.kopring.chat.thread.entity.ThreadEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import java.time.Instant
import java.util.Date

@Entity
data class ChatEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long?,

    @Column(nullable = false, columnDefinition = "TEXT")
    val question: String,

    @Column(nullable = false, columnDefinition = "TEXT")
    val answer: String,

    @Column(nullable = false, updatable = false)
    val createdAt: Instant = Instant.now(),

    /** 이 채팅이 속한 스레드 */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "thread_id", nullable = false)
    var thread: ThreadEntity? = null
) {
    companion object {
        fun create(question: String, answer: String, thread: ThreadEntity): ChatEntity {
            return ChatEntity(null, question, answer, Instant.now(), thread)
        }
    }
}
