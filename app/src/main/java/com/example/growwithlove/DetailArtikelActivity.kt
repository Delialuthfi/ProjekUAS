package com.example.growwithlove

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailArtikelActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_artikel)

        val judul = intent.getStringExtra("judul")
        val isi = intent.getStringExtra("isi")
        val imageResId = intent.getIntExtra("gambar", R.drawable.logo_fixxx) // default jika tidak ada

        val tvJudul = findViewById<TextView>(R.id.tvJudul)
        val tvIsi = findViewById<TextView>(R.id.tvIsi)
        val imgArtikel = findViewById<ImageView>(R.id.imgArtikel)

        tvJudul.text = judul
        tvIsi.text = isi
        imgArtikel.setImageResource(imageResId)
    }
}
