package com.rlebranchu.demosupabaseandroid.framework.domain.validation

import com.rlebranchu.demosupabaseandroid.R
import com.rlebranchu.demosupabaseandroid.framework.utils.RegexUtils.Companion.isEmail

class EmailValidator : Validator<String> {
    override fun validate(value: String): ValidationResult {
        return when {
            value.isBlank() -> ValidationResult.Invalid(
                ValidationError(R.string.validation_email_invalid)
            )

            !value.isEmail -> ValidationResult.Invalid(
                ValidationError(R.string.validation_email_invalid)
            )

            else -> ValidationResult.Valid
        }
    }
}
