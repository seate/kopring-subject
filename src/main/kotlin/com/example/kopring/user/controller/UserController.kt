package com.example.kopring.user.controller

import com.example.kopring.user.dto.request.LoginRequestDto
import com.example.kopring.user.dto.request.RegisterRequestDto
import com.example.kopring.user.dto.response.LoginResponseDto
import com.example.kopring.user.dto.response.RegisterResponseDto
import com.example.kopring.user.service.UserService
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/users")
class UserController(private val userService: UserService) {

    @PostMapping("/register")
    fun register(registerRequestDto: RegisterRequestDto): RegisterResponseDto {
        val id = userService.register(
            registerRequestDto.email,
            registerRequestDto.password,
            registerRequestDto.name
        )

        return RegisterResponseDto(id)
    }

    @PostMapping("/login")
    fun login(loginRequestDto: LoginRequestDto): LoginResponseDto {
        // refreshToken 생략
        val accessToken = userService.login(loginRequestDto.email, loginRequestDto.password)

        return LoginResponseDto(accessToken)
    }
}