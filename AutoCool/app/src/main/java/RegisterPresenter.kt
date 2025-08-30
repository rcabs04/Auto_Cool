package com.example.autocool

class RegisterPresenter {

    fun onRegisterClicked(username: String, email: String, password: String, confirmPassword: String): String {
        return when {
            username.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() ->
                "Please fill in all fields"

            !email.contains("@") ->
                "Please enter a valid email"

            password.length < 6 ->
                "Password must be at least 6 characters"

            password != confirmPassword ->
                "Passwords do not match"

            else -> "Registration successful! Welcome $username"
        }
    }
}