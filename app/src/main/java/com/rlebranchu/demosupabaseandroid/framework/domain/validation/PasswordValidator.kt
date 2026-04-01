package com.rlebranchu.demosupabaseandroid.framework.domain.validation

import com.rlebranchu.demosupabaseandroid.R

class PasswordValidator : Validator<String> {
    override fun validate(value: String): ValidationResult {
        return when {
            value.length < 8 -> ValidationResult.Invalid(
                ValidationError(R.string.validation_password_length_required)
            )

            !value.any { it.isDigit() } -> ValidationResult.Invalid(
                ValidationError(R.string.validation_password_digit_required)
            )

            !value.any { it.isUpperCase() } -> ValidationResult.Invalid(
                ValidationError(R.string.validation_password_uppercase_required)
            )

            !value.any { it.isLowerCase() } -> ValidationResult.Invalid(
                ValidationError(R.string.validation_password_lowercase_required)
            )

            !value.any { !it.isLetterOrDigit() } -> ValidationResult.Invalid(
                ValidationError(R.string.validation_password_special_char_required)
            )

            else -> ValidationResult.Valid
        }
    }

    companion object {
        fun hasMinLength(password: String): Boolean = password.length >= 8
        fun hasDigit(password: String): Boolean = password.any { it.isDigit() }
        fun hasUpperCase(password: String): Boolean = password.any { it.isUpperCase() }
        fun hasLowerCase(password: String): Boolean = password.any { it.isLowerCase() }
        fun hasSpecialCharacter(password: String): Boolean = password.any { !it.isLetterOrDigit() }
    }
}
