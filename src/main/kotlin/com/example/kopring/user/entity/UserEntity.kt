package com.example.kopring.user.entity

import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import lombok.AccessLevel
import lombok.NoArgsConstructor
import java.time.Instant

@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
data class UserEntity(
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    var id: Long?,
    val email: String,
    val password: String,
    val username: String,
    val createdAt: Instant,
    @Enumerated(EnumType.STRING)
    val priority: Priority
) {

    fun isUsernamePasswordCorrect(username: String, password: String): Boolean {
        return this.username == username && this.password == password
    }

    companion object {
        fun createMember(userEmail: String, password: String, name: String): UserEntity {
            return create(userEmail, password, name, Priority.MEMBER)
        }

        fun createAdmin(userEmail: String, password: String, name: String): UserEntity {
            return create(userEmail, password, name, Priority.ADMIN)
        }


        private fun create(userEmail: String, password: String, name: String, priority: Priority): UserEntity {
            return UserEntity(null, userEmail, password, name, Instant.now(), priority)
        }
    }
}