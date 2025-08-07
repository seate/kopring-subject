package com.example.kopring.chat.thread.entity

import com.example.kopring.chat.chat.entity.ChatEntity
import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Index
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import org.springframework.stereotype.Indexed
import java.time.Instant

@Entity
@Table(
    indexes = [Index(name = "idx_thread_user_id", columnList = "userId")]
)
@Indexed
class ThreadEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false, updatable = false)
    val createdAt: Instant,

    @Column(nullable = false)
    var updatedAt: Instant,

    /** 스레드를 생성한 사용자 ID */
    @Column(nullable = false, updatable = false)
    val userId: Long,

    /** 이 스레드에 속한 채팅 목록 */
    @OneToMany(mappedBy = "thread", cascade = [CascadeType.ALL], orphanRemoval = true, fetch = FetchType.LAZY)
    val chats: MutableList<ChatEntity>
) {
    /** 새 채팅이 추가될 때 호출하여 updatedAt 갱신 */
    fun addChat(chat: ChatEntity) {
        chats.add(chat)
        chat.thread = this
        updatedAt = chat.createdAt
    }

    fun isUpdatedBefore(availableMinute: Long): Boolean {
        return updatedAt.isBefore(Instant.now().minusSeconds(availableMinute * 60))
    }


    companion object {
        fun create(userId: Long): ThreadEntity {
            return ThreadEntity(null, Instant.now(), Instant.now(), userId, mutableListOf())
        }
    }
}