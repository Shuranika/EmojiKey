package com.example.emojikey.ui.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.emojikey.data.LoginRepository
import com.example.emojikey.data.Result
import android.util.Patterns


import com.example.emojikey.R

class LoginViewModel(private val loginRepository: LoginRepository) : ViewModel() {

    private val _loginForm = MutableLiveData<LoginFormState>()
    val loginFormState: LiveData<LoginFormState> = _loginForm

    private val _loginResult = MutableLiveData<LoginResult>()
    val loginResult: LiveData<LoginResult> = _loginResult

    fun login(username: String, password: String) {
        val result = loginRepository.login(username, password)

        if (result is Result.Success) {
            _loginResult.value =
                LoginResult(success = LoggedInUserView(displayName = result.data.displayName))
        } else {
            _loginResult.value = LoginResult(error = R.string.login_failed)
        }
    }

    fun loginDataChanged(username: String, password: String) {
        val passError = getPasswordError(password)

        if (!isUserNameValid(username)) {
            _loginForm.value = LoginFormState(usernameError = R.string.invalid_username)
        } else if (passError != null) {
            _loginForm.value = LoginFormState(passwordError = passError)
        } else {
            _loginForm.value = LoginFormState(isDataValid = true)
        }
    }

    private fun isUserNameValid(username: String) =
        username.isNotBlank()

    private fun getPasswordError(password: String): Int? =
        when {
            password.length < 16 -> R.string.pass_error_length
            !password.any { it.isUpperCase() } -> R.string.pass_error_upper
            !password.any { it.isLowerCase() } -> R.string.pass_error_lower
            !password.any { it.isDigit() } -> R.string.pass_error_digit
            !password.any { !it.isLetterOrDigit() } -> R.string.pass_error_special
            else -> null
        }
}