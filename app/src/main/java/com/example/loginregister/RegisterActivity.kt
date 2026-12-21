package com.example.loginregister

import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class RegisterActivity : AppCompatActivity() {

    private lateinit var tvError: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val store = UserStore(this)

        val etUsername = findViewById<TextInputEditText>(R.id.etUsername)
        val etEmail = findViewById<TextInputEditText>(R.id.etEmail)
        val etPassword = findViewById<TextInputEditText>(R.id.etPassword)
        val etConfirm = findViewById<TextInputEditText>(R.id.etConfirm)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val tvLogin = findViewById<TextView>(R.id.tvLogin)
        tvError = findViewById(R.id.tvError)

        btnRegister.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()
            val confirm = etConfirm.text.toString()

            when {
                username.isEmpty() || email.isEmpty() || password.isEmpty() || confirm.isEmpty() ->
                    showError("Semua kolom harus diisi")

                !Patterns.EMAIL_ADDRESS.matcher(email).matches() ->
                    showError("Format email tidak valid")

                password.length < 6 ->
                    showError("Password minimal 6 karakter")

                password != confirm ->
                    showError("Konfirmasi password tidak sama")

                !store.register(username, email, password) ->
                    showError("Username sudah dipakai")

                else -> {
                    Toast.makeText(this, "Registrasi berhasil! Silakan login.", Toast.LENGTH_SHORT).show()
                    finish() // kembali ke halaman Login
                }
            }
        }

        tvLogin.setOnClickListener { finish() }
    }

    private fun showError(message: String) {
        tvError.text = message
        tvError.visibility = View.VISIBLE
    }
}