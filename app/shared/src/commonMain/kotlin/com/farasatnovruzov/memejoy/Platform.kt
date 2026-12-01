package com.farasatnovruzov.memejoy

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform