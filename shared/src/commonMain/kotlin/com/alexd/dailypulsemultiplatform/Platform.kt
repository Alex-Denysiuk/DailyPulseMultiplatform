package com.alexd.dailypulsemultiplatform

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform