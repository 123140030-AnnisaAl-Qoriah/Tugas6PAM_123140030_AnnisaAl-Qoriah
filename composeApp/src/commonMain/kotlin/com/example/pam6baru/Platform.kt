package com.example.pam6baru

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform