package com.mpl.dailypulse

import kotlinx.coroutines.CoroutineScope

expect open class BaseViewmodel() {

    val scope: CoroutineScope

}