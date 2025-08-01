package com.example.growwithlove

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import android.widget.Toast
import android.widget.LinearLayout
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AlertDialog

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val sharedPref = getSharedPreferences("user_pref", MODE_PRIVATE)
        val role = sharedPref.getString("role", "")

        val btnChatList = findViewById<Button>(R.id.btnDaftarChat)
        btnChatList.visibility = if (role == "dokter") View.VISIBLE else View.GONE

        // Parenting Tips
        findViewById<CardView>(R.id.cardParentingTips).setOnClickListener {
            startActivity(Intent(this, ParentingTipsActivity::class.java))
        }

        // Konsultasi
        findViewById<ImageView>(R.id.cardTes).setOnClickListener {
            startActivity(Intent(this, KonsultasiActivity::class.java))
        }

        // Artikel
        findViewById<ImageView>(R.id.cardArtikel).setOnClickListener {
            startActivity(Intent(this, ArtikelActivity::class.java))
        }

        // Video
        findViewById<ImageView>(R.id.cardVideo).setOnClickListener {
            startActivity(Intent(this, VideoActivity::class.java))
        }

        // Perkembangan Anak
        findViewById<ImageView>(R.id.cardPerkembangan).setOnClickListener {
            startActivity(Intent(this, ChildGrowthActivity::class.java))
        }

        // Artikel penting 1
        findViewById<LinearLayout>(R.id.artikel1).setOnClickListener {
            val intent = Intent(this, DetailArtikelActivity::class.java)
            intent.putExtra("judul", "5 Tips Parenting Efektif untuk Anak Usia Dini")
            intent.putExtra(
                "isi", "Berikan Perhatian Penuh\n\n" +
                        "Anak-anak membutuhkan perhatian dari orang tua. Luangkan waktu setiap hari untuk bermain, bercerita, atau sekadar mendengarkan mereka.\n\n" +
                        "Terapkan Rutinitas\n\n" +
                        "Jadwal yang teratur seperti jam tidur, makan, dan belajar membantu anak merasa aman dan nyaman.\n\n" +
                        "Disiplin dengan Cinta\n\n" +
                        "Ajarkan batasan dengan cara yang lembut tapi tegas. Hindari membentak, dan jelaskan kenapa suatu tindakan tidak diperbolehkan.\n\n" +
                        "Puji Perilaku Baik\n\n" +
                        "Ketika anak melakukan hal positif, beri pujian agar mereka merasa dihargai. Ini akan membentuk perilaku baik secara alami.\n\n" +
                        "Jadilah Contoh yang Baik\n\n" +
                        "Anak belajar dari meniru. Perlihatkan sikap sopan, sabar, dan empati di depan mereka."
            )
            intent.putExtra("gambar", R.drawable.logo_fixxx) // ganti dengan resource gambarmu
            startActivity(intent)
        }

        // Artikel penting 2
        findViewById<LinearLayout>(R.id.artikel2).setOnClickListener {
            val intent = Intent(this, DetailArtikelActivity::class.java)
            intent.putExtra("judul", "Manajemen Perilaku Anak")
            intent.putExtra("isi", "Isi artikel lengkap untuk Manajemen Perilaku Anak...")
            startActivity(intent)
        }

        // Logout
        findViewById<Button>(R.id.btnLogout).setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Yakin ingin keluar?")
                .setPositiveButton("Ya") { _, _ ->
                    getSharedPreferences("user_pref", MODE_PRIVATE).edit().clear().apply()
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
