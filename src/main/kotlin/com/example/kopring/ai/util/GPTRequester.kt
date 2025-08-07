package com.example.kopring.ai.util

import org.springframework.stereotype.Component
import org.springframework.stereotype.Service


@Component("GPT")
class GPTRequester : AIRequester {

    // 호출 생략
    override fun request(question: String): String {
        return "answer"
    }
}