package com.example.feature_a

import com.example.core.Core

object FeatureA {
    fun hello(): String = "Hello from Feature A! (${Core.greet()})"
}
