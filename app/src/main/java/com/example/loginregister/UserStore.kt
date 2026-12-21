package com.example.loginregister

import android.content.Context


/**
 * Menyimpan data akun di SharedPreferences (penyimpanan kecil bawaan Android).
 * Cocok untuk belajar. Untuk aplikasi sungguhan, pakai server/database
 * dan jangan simpan password sebagai teks biasa.
 */
class UserStore(context: Context) {

    private val prefs = context.getSharedPreferences("users", Context.MODE_PRIVATE)

    private fun key(username: String) = "user_" + username.trim().lowercase()

    // Mengembalikan false kalau username sudah dipakai
    fun register(username: String, email: String, password: String): Boolean {
        if (prefs.contains(key(username))) return false
        prefs.edit().putString(key(username), "$email|$password").apply()
        return true
    }

    fun login(username: String, password: String): Boolean {
        val data = prefs.getString(key(username), null) ?: return false
        return data.substringAfter("|") == password
    }

    fun getEmail(username: String): String {
        val data = prefs.getString(key(username), null) ?: return ""
        return data.substringBefore("|")
    }

    // "Remember me"
    fun saveSession(username: String) {
        prefs.edit().putString("session", username.trim()).apply()
    }

    fun getSession(): String? = prefs.getString("session", null)

    fun clearSession() {
        prefs.edit().remove("session").apply()
    }
}