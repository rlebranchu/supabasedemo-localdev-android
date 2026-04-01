package com.rlebranchu.demosupabaseandroid.framework.utils

class RegexUtils {
    companion object {
        private val emailPatternRegex = Regex(
            "[a-zA-Z0-9\\+\\.\\_\\%\\-\\+]{1,256}" +
                    "\\@" +
                    "[a-zA-Z0-9][a-zA-Z0-9\\-]{0,64}" +
                    "(" +
                    "\\." +
                    "[a-zA-Z0-9][a-zA-Z0-9\\-]{0,25}" +
                    ")+"
        )

        private fun String.matchRegex(
            regex: Regex,
        ): Boolean {
            return matches(
                regex = regex,
            )
        }

        val String.isEmail: Boolean
            get() = matchRegex(
                regex = emailPatternRegex,
            )
    }
}