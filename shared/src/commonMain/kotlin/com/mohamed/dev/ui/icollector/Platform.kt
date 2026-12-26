package com.mohamed.dev.ui.icollector

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
