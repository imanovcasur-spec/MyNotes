package com.example.mynotes

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private val validUsername = "admin"
    private val validPassword = "1234"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString()

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Bütün xanaları doldurun", Toast.LENGTH_SHORT).show()
            } else if (username == validUsername && password == validPassword) {
                Toast.makeText(this, "Giriş uğurludur", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "İstifadəçi adı və ya parol yanlışdır", Toast.LENGTH_SHORT).show()
            }
        }
    }
}