package com.rlebranchu.demosupabaseandroid.framework.domain.validation

/**
 * Base interface for field validators
 */
interface Validator<T> {
    fun validate(value: T): ValidationResult
}

/**
 * Result of a validation
 */
sealed class ValidationResult {
    data object Valid : ValidationResult()
    data class Invalid(val error: ValidationError) : ValidationResult()

    val isValid: Boolean
        get() = this is Valid

    val isInvalid: Boolean
        get() = this is Invalid

    fun errorOrNull(): ValidationError? = when (this) {
        is Valid -> null
        is Invalid -> error
    }
}

/**
 * Validation error with message resource
 */
data class ValidationError(
    @androidx.annotation.StringRes val messageRes: Int,
)
