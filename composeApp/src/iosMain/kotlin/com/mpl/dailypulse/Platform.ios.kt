package com.mpl.dailypulse

import platform.Foundation.NSLog
import platform.UIKit.UIDevice
import platform.UIKit.UIScreen


actual class Platform() {
    actual val name: String
        get() = UIDevice.currentDevice.systemName
    actual val osVesion: String
        get() = UIDevice.currentDevice.systemVersion
    actual val deviceModel: String
        get() = UIDevice.currentDevice.model
    actual val density: Int
        get() = UIScreen.mainScreen.scale.toInt()

    actual fun logSystemInfo() {
        NSLog(
            "($name $osVesion $deviceModel $density)"
        )
    }

}