package com.mpl.dailypulse

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

actual open class BaseViewmodel : ViewModel() {

    actual val scope = viewModelScope
}