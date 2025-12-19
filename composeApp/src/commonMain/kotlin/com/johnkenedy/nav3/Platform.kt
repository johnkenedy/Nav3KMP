package com.johnkenedy.nav3

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform