package com.example.growwithlove.model

data class Akun(
    val email: String? = "",
    val password: String? = "",
    val role: String? = "" // admin / dokter / user
)
