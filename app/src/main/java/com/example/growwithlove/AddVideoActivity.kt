package com.example.growwithlove

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase

class AddVideoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_video)

        val etJudul = findViewById<EditText>(R.id.etJudulVideo)
        val etUrl = findViewById<EditText>(R.id.etUrlVideo)
        val btnSimpan = findViewById<Button>(R.id.btnSimpanVideo)

        btnSimpan.setOnClickListener {
            val judul = etJudul.text.toString().trim()
            val url = etUrl.text.toString().trim()

            if (judul.isEmpty() || url.isEmpty()) {
                Toast.makeText(this, "Isi semua data!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val db = FirebaseDatabase.getInstance().getReference("video")
            val id = db.push().key ?: return@setOnClickListener
            val data = mapOf("id" to id, "judul" to judul, "url" to url)

            db.child(id).setValue(data).addOnSuccessListener {
                Toast.makeText(this, "Video berhasil ditambahkan", Toast.LENGTH_SHORT).show()
                finish()
            }.addOnFailureListener {
                Toast.makeText(this, "Gagal menyimpan video", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
