package com.example.autocool

class LoginPresenter {

    fun onLoginClicked(username: String, password: String): String {
        return if (username.isEmpty() || password.isEmpty()) {
            "Please fill in both fields"
        } else if (password.length < 6) {
            "Password must be at least 6 characters"
        } else {
            "Welcome $username!"
        }
    }
}
