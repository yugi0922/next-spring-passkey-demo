package com.example.passkey_backend.config

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.config.Customizer
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.web.SecurityFilterChain

@Configuration
class SecurityConfig {
    @Bean
    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain {
        http
            .authorizeHttpRequests {
                it.anyRequest().permitAll()   // 一時的にすべて許可
            }
            .csrf { it.disable() }            // API構成のため無効化
            .formLogin { it.disable() }       // デフォルトログインフォームを無効化

            // ★ Passkey (WebAuthn) 有効化
            .webAuthn { webauthn ->
                webauthn
                    .rpId("localhost")
                    .attestationOptionsEndpoint("/webauthn/register/options")
                    .assertionOptionsEndpoint("/webauthn/authenticate/options")
            }
        return http.build()
    }
}