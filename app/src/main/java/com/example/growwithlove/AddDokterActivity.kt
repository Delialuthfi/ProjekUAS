package com.example.growwithlove

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.growwithlove.model.Dokter
import com.google.firebase.database.FirebaseDatabase

class AddDokterActivity : AppCompatActivity() {

    private lateinit var etNama: EditText
    private lateinit var etJabatan: EditText
    private lateinit var etHarga: EditText
    private lateinit var spinnerGender: Spinner
    private lateinit var spinnerJenis: Spinner
    private lateinit var btnSimpan: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_dokter)

        // Inisialisasi view
        etNama = findViewById(R.id.etNama)
        etJabatan = findViewById(R.id.etJabatan)
        etHarga = findViewById(R.id.etHarga)
        spinnerGender = findViewById(R.id.spinnerGender)
        spinnerJenis = findViewById(R.id.spinnerJenis)
        btnSimpan = findViewById(R.id.btnSimpanDokter)

        // Isi pilihan Spinner Gender
        val genderOptions = arrayOf("Laki-laki", "Perempuan")
        spinnerGender.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, genderOptions)

        // Isi pilihan Spinner Jenis Tenaga Ahli
        val jenisOptions = arrayOf("Psikolog", "Dokter Spesialis Anak")
        spinnerJenis.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, jenisOptions)

        // Ketika tombol simpan diklik
        btnSimpan.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val jabatan = etJabatan.text.toString().trim()
            val harga = etHarga.text.toString().trim()  // simpan sebagai String
            val gender = spinnerGender.selectedItem.toString()
            val jenis = spinnerJenis.selectedItem.toString()

            // Validasi input
            if (nama.isEmpty() || jabatan.isEmpty() || harga.isEmpty()) {
                Toast.makeText(this, "Semua field wajib diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (harga.toIntOrNull() == null) {
                Toast.makeText(this, "Harga harus berupa angka", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Simpan ke Firebase
            val dbRef = FirebaseDatabase.getInstance().getReference("dokter")
            val id = dbRef.push().key

            if (id != null) {
                val dokter = Dokter(
                    id = id,
                    nama = nama,
                    jabatan = jabatan,
                    harga = harga, // harga tetap disimpan sebagai String
                    gender = gender,
                    jenis = jenis
                )

                dbRef.child(id).setValue(dokter)
                    .addOnSuccessListener {
                        Toast.makeText(this, "Dokter berhasil ditambahkan", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                    .addOnFailureListener {
                        Toast.makeText(this, "Gagal menambahkan dokter", Toast.LENGTH_SHORT).show()
                    }
            } else {
                Toast.makeText(this, "Gagal membuat ID unik untuk dokter", Toast.LENGTH_SHORT).show()
            }

        }
    }
}
