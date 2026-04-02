package com.demo.mviapplication.view.screens

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

//1.UI as stateless
@Composable
fun LoginContent(
    email: String,
    password: String,
    emailError: Boolean,
    passwordError: Boolean,
    isButtonEnable: Boolean,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onLoginClick: () -> Unit,
    onRegisterClick: () -> Unit,
    onForgotClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Login",
            color = Color.Blue,
            fontFamily = FontFamily.Cursive,
            fontWeight = FontWeight.Bold,
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = email,
            onValueChange = onEmailChange,
            label = { Text("Enter Email") },
            isError = emailError
        )
        Spacer(modifier = Modifier.height(4.dp))
        if (emailError) {
            Text(
                text = "Invalid Email",
                color = Color.Red,
                fontSize = 12.sp
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = password,
            onValueChange = onPasswordChange,
            label = { Text("Enter Password") },
            visualTransformation = PasswordVisualTransformation(),
            isError = passwordError
        )
        Spacer(modifier = Modifier.height(4.dp))
        if (passwordError) {
            Text(
                text = "Password must be at least 6 characters",
                color = Color.Red,
                fontSize = 12.sp
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Forgot Password?",
            color = Color.Blue,
            modifier = Modifier
                .clickable { onForgotClick() }
                .padding(8.dp)
                .align(Alignment.End)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = onLoginClick, enabled = isButtonEnable) {
            Text("Login")
        }
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "Register Now", color = Color.Blue, modifier = Modifier
                .clickable { onRegisterClick() }
                .padding(8.dp)
        )
    }
}

//2.Create stateful wrapper
@Composable
fun LoginScreen() {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val isEmailValid = email.contains("@")
    val isPasswordValid = password.length >= 6

    val showEmailError = email.isNotEmpty() && !isEmailValid
    val showPasswordError = password.isNotEmpty() && !isPasswordValid

    val isButtonEnable = isEmailValid && isPasswordValid
    val context = LocalContext.current
    LoginContent(
        email = email,
        password = password,
        emailError = showEmailError,
        passwordError = showPasswordError,
        isButtonEnable = isButtonEnable,
        onEmailChange = { email = it },
        onPasswordChange = { password = it },
        onLoginClick = { Toast.makeText(context,"Login Button Clicked.",Toast.LENGTH_SHORT).show() },
        onRegisterClick = { Toast.makeText(context,"Register Button Clicked.",Toast.LENGTH_SHORT).show() },
        onForgotClick = { Toast.makeText(context,"Forgot Button Clicked.",Toast.LENGTH_SHORT).show() }
    )
}
@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    LoginContent(
        email = "",
        password = "",
        emailError = true,
        passwordError = true,
        isButtonEnable = true,
        onEmailChange = {},
        onPasswordChange = {},
        onLoginClick = {},
        onRegisterClick = {},
        onForgotClick = {}
    )
}
