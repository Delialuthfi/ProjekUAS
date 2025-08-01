package com.example.growwithlove

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog


class DokterDashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dokter_dashboard)

        val btnBalasChat = findViewById<Button>(R.id.btnBalasChat)
        val btnTambahArtikel = findViewById<Button>(R.id.btnTambahArtikel)
        val btnTambahVideo = findViewById<Button>(R.id.btnTambahVideo)

        btnBalasChat.setOnClickListener {
            startActivity(Intent(this, DaftarChatActivity::class.java)) // nanti dibuat juga
        }

        btnTambahArtikel.setOnClickListener {
            startActivity(Intent(this, AddArtikelActivity::class.java))
        }

        btnTambahVideo.setOnClickListener {
            startActivity(Intent(this, AddVideoActivity::class.java))
        }
        val btnLogout = findViewById<Button>(R.id.btnLogout)
        btnLogout.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Yakin ingin keluar?")
                .setPositiveButton("Ya") { _, _ ->
                    val editor = getSharedPreferences("user_pref", MODE_PRIVATE).edit()
                    editor.clear()
                    editor.apply()

                    val intent = Intent(this, LoginActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                }
                .setNegativeButton("Batal", null)
                .show()
        }


    }

    }

