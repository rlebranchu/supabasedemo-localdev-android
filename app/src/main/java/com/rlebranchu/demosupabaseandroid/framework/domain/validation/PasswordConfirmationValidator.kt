package com.rlebranchu.demosupabaseandroid.framework.domain.validation

import com.rlebranchu.demosupabaseandroid.R

class PasswordConfirmationValidator(
    private val password: String,
) : Validator<String> {
    override fun validate(value: String): ValidationResult {
        return if (value == password) {
            ValidationResult.Valid
        } else {
            ValidationResult.Invalid(
                ValidationError(R.string.validation_password_mismatch)
            )
        }
    }
}
