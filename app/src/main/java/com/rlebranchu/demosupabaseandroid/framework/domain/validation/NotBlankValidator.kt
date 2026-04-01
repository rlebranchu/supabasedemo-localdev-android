package com.rlebranchu.demosupabaseandroid.framework.domain.validation

import com.rlebranchu.demosupabaseandroid.R

class NotBlankValidator : Validator<String> {
    override fun validate(value: String): ValidationResult {
        return if (value.isNotBlank()) {
            ValidationResult.Valid
        } else {
            ValidationResult.Invalid(
                ValidationError(R.string.validation_field_required)
            )
        }
    }
}
