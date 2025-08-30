package com.example.autocool

class ForgotPasswordPresenter {

    fun onForgotPasswordClicked(email: String): String {
        return when {
            email.isEmpty() -> "Please enter your email"
            !email.contains("@") -> "Please enter a valid email"
            else -> "Password reset link has been sent to $email"
        }
    }
}
