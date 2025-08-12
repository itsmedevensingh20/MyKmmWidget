package com.devendra.mykmmwidget

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform