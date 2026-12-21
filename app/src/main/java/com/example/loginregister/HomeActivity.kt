package com.example.loginregister

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val store = UserStore(this)
        val username = intent.getStringExtra("USERNAME") ?: ""
        val email = store.getEmail(username)

        val tvGreeting = findViewById<TextView>(R.id.tvGreeting)
        val tvEmail = findViewById<TextView>(R.id.tvEmail)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        tvGreeting.text = "Halo, $username!"
        if (email.isEmpty()) {
            tvEmail.visibility = View.GONE
        } else {
            tvEmail.text = email
        }

        btnLogout.setOnClickListener {
            store.clearSession()
            val intent = Intent(this, LoginActivity::class.java)
            // Hapus semua halaman sebelumnya supaya tombol back tidak balik ke Home
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}