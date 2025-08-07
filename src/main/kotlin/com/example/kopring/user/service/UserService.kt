package com.example.kopring.user.service

import com.example.kopring.global.authorization.JwtService
import com.example.kopring.user.entity.UserEntity
import com.example.kopring.user.repository.UserRepository
import org.springframework.stereotype.Service

@Service
class UserService(
    private val userRepository: UserRepository,
    private val jwtService: JwtService,
) {

    fun register(userEmail: String, password: String, name: String): Long {
        if (isUsernameExist(userEmail)) {
            throw IllegalStateException("Username already exists")
        }

        return UserEntity.createMember(userEmail, password, name).id!!
    }

    private fun isUsernameExist(username: String): Boolean = userRepository.findByUsername(username).isPresent


    // 비밀번호 단방향 암호화 생략
    fun login(username: String, password: String): String {
        val optionalUser = userRepository.findByUsername(username)

        if (optionalUser.isEmpty) {
            throw IllegalStateException("Username not exists")
        }

        val user = optionalUser.get()
        if (!user.isUsernamePasswordCorrect(username, password)) {
            throw IllegalArgumentException("Wrong password")
        }

        return jwtService.generateToken(user.id!!)
    }


}