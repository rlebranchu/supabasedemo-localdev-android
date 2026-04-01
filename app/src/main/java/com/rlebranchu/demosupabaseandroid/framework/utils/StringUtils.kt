package com.rlebranchu.demosupabaseandroid.framework.utils

fun String?.nullIfBlank(): String? {
    return this?.takeIf { it.isNotBlank() }
}