package com.rlebranchu.demosupabaseandroid.framework.presentation.model

import com.rlebranchu.demosupabaseandroid.framework.domain.validation.ValidationError
import com.rlebranchu.demosupabaseandroid.framework.domain.validation.ValidationResult
import com.rlebranchu.demosupabaseandroid.framework.domain.validation.Validator

/**
 * Represents the state of a form field with validation
 */
data class FieldState<T>(
    val value: T,
    val validationResult: ValidationResult = ValidationResult.Valid,
    val isTouched: Boolean = false,
) {
    val isValid: Boolean
        get() = validationResult.isValid

    val isInvalid: Boolean
        get() = validationResult.isInvalid

    val showError: Boolean
        get() = isTouched && isInvalid

    val error: ValidationError?
        get() = if (showError) validationResult.errorOrNull() else null

    companion object {
        fun <T> initial(value: T): FieldState<T> = FieldState(
            value = value,
            validationResult = ValidationResult.Valid,
            isTouched = false,
        )
    }
}

/**
 * Extension functions for FieldState
 */
fun <T> FieldState<T>.validate(validator: Validator<T>): FieldState<T> {
    return copy(
        validationResult = validator.validate(value),
    )
}

fun <T> FieldState<T>.setValue(newValue: T): FieldState<T> {
    return copy(
        value = newValue,
        isTouched = true,
    )
}

fun <T> FieldState<T>.touch(): FieldState<T> {
    return copy(
        isTouched = true,
    )
}

fun <T> FieldState<T>.reset(newValue: T): FieldState<T> {
    return FieldState.initial(newValue)
}
