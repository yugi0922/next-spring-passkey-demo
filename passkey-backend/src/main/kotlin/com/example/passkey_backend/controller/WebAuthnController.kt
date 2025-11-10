package com.example.passkey_backend.controller

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController
import java.util.*

@RestController
class WebAuthnController {

    // 仮のチャレンジ発行API
    @GetMapping("/webauthn/register/options")
    fun registerOptions(): Map<String, String> {
        val challenge = Base64.getUrlEncoder().withoutPadding()
            .encodeToString(UUID.randomUUID().toString().toByteArray())
        return mapOf("challenge" to challenge)
    }
}
