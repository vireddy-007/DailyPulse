package com.mpl.dailypulse

expect class Platform {
    val name: String
    val osVesion: String
    val deviceModel: String
    val density: Int

    fun logSystemInfo()
}