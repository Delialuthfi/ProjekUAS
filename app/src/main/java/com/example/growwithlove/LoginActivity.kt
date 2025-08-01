package com.example.growwithlove

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.*

class LoginActivity : AppCompatActivity() {

    private lateinit var dbRef: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        dbRef = FirebaseDatabase.getInstance().getReference("akun")

        val etEmail = findViewById<EditText>(R.id.etEmailLogin)
        val etPassword = findViewById<EditText>(R.id.etPasswordLogin)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvDaftar = findViewById<TextView>(R.id.tvDaftar)

        btnLogin.setOnClickListener {
            val emailText = etEmail.text.toString().trim()
            val passText = etPassword.text.toString().trim()

            if (emailText.isEmpty() || passText.isEmpty()) {
                Toast.makeText(this, "Isi semua kolom!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            dbRef.addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    var found = false

                    for (userSnapshot in snapshot.children) {
                        val emailDb = userSnapshot.child("email").getValue(String::class.java)
                        val passDb = userSnapshot.child("password").getValue(String::class.java)
                        val roleDb = userSnapshot.child("role").getValue(String::class.java)

                        if (emailDb == emailText && passDb == passText) {
                            found = true

                            val userId = userSnapshot.key ?: ""

                            // ✅ Simpan user_id dan role ke SharedPreferences
                            val editor = getSharedPreferences("user_pref", MODE_PRIVATE).edit()
                            editor.putString("user_id", userId)
                            editor.putString("role", roleDb)
                            editor.apply()

                            // Navigasi sesuai role
                            when (roleDb) {
                                "admin" -> {
                                    startActivity(Intent(this@LoginActivity, AdminDashboardActivity::class.java))
                                }
                                "dokter" -> {
                                    startActivity(Intent(this@LoginActivity, DokterDashboardActivity::class.java))
                                }
                                "user" -> {
                                    startActivity(Intent(this@LoginActivity, HomeActivity::class.java))
                                }
                                else -> {
                                    Toast.makeText(this@LoginActivity, "Role tidak dikenali!", Toast.LENGTH_SHORT).show()
                                }
                            }
                            finish()
                            break
                        }
                    }

                    if (!found) {
                        Toast.makeText(this@LoginActivity, "Email atau password salah!", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    Toast.makeText(this@LoginActivity, "Gagal mengambil data: ${error.message}", Toast.LENGTH_SHORT).show()
                }
            })
        }

        tvDaftar.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}
