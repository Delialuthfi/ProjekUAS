package com.example.growwithlove

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase

class AddArtikelActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_artikel)

        val etJudul = findViewById<EditText>(R.id.etJudulArtikel)
        val etIsi = findViewById<EditText>(R.id.etIsiArtikel)
        val btnSimpan = findViewById<Button>(R.id.btnSimpanArtikel)

        btnSimpan.setOnClickListener {
            val judul = etJudul.text.toString().trim()
            val isi = etIsi.text.toString().trim()

            if (judul.isEmpty() || isi.isEmpty()) {
                Toast.makeText(this, "Isi semua data!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val db = FirebaseDatabase.getInstance().getReference("artikel")
            val id = db.push().key ?: return@setOnClickListener
            val data = mapOf("id" to id, "judul" to judul, "isi" to isi)

            db.child(id).setValue(data).addOnSuccessListener {
                Toast.makeText(this, "Artikel berhasil ditambahkan", Toast.LENGTH_SHORT).show()
                finish()
            }.addOnFailureListener {
                Toast.makeText(this, "Gagal menyimpan artikel", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
