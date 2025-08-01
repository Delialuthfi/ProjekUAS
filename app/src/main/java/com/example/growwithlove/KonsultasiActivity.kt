package com.example.growwithlove

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.growwithlove.model.Dokter
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.firebase.database.*

class KonsultasiActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: KonsultasiAdapter
    private lateinit var listDokter: ArrayList<Dokter>
    private lateinit var dbRef: DatabaseReference
    private lateinit var btnAddDokter: FloatingActionButton

    private lateinit var spinnerHarga: Spinner
    private lateinit var spinnerTenagaAhli: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_konsultasi)

        recyclerView = findViewById(R.id.recyclerKonsultasi)
        recyclerView.layoutManager = LinearLayoutManager(this)
        listDokter = ArrayList()

        val sharedPref = getSharedPreferences("user_pref", MODE_PRIVATE)
        val currentRole = sharedPref.getString("role", "user") ?: "user"
        val currentUserId = sharedPref.getString("user_id", "defaultUser") ?: "defaultUser"

        adapter = KonsultasiAdapter(listDokter) { dokter ->
            val dokterId = dokter.id ?: "unknownDokter"
            val chatId = if (currentRole == "user") {
                "chat_${currentUserId}_$dokterId"
            } else {
                "chat_${dokterId}_$currentUserId"
            }

            val intent = Intent(this, ChatActivity::class.java)
            intent.putExtra("nama", dokter.nama)
            intent.putExtra("jabatan", dokter.jabatan)
            intent.putExtra("chatId", chatId)
            startActivity(intent)
        }
        recyclerView.adapter = adapter

        spinnerHarga = findViewById(R.id.spinnerHarga)
        spinnerTenagaAhli = findViewById(R.id.spinnerTenagaAhli)

        val hargaOptions = arrayOf("Semua", "Termurah", "Termahal")
        spinnerHarga.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, hargaOptions)

        val jenisOptions = arrayOf("Semua", "Dokter Spesialis Anak", "Psikolog")
        spinnerTenagaAhli.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, jenisOptions)

        spinnerHarga.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                applyFilterAndSort()
            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }

        spinnerTenagaAhli.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                applyFilterAndSort()
            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }

        // Ambil data dokter dari Firebase
        dbRef = FirebaseDatabase.getInstance().getReference("dokter")
        dbRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                listDokter.clear()
                for (dokterSnap in snapshot.children) {
                    val dokter = dokterSnap.getValue(Dokter::class.java)
                    if (dokter != null) {
                        listDokter.add(dokter)
                    }
                }
                applyFilterAndSort()
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@KonsultasiActivity, "Gagal ambil data dokter", Toast.LENGTH_SHORT).show()
            }
        })

        btnAddDokter = findViewById(R.id.btnAddDokter)
        if (currentRole == "admin" || currentRole == "dokter") {
            btnAddDokter.show()
        } else {
            btnAddDokter.hide()
        }

        btnAddDokter.setOnClickListener {
            startActivity(Intent(this, AddDokterActivity::class.java))
        }
    }

    private fun applyFilterAndSort() {
        var filtered = listDokter.toList()

        val selectedJenis = spinnerTenagaAhli.selectedItem.toString()
        if (selectedJenis != "Semua") {
            filtered = filtered.filter { it.jabatan == selectedJenis }
        }

        val selectedHarga = spinnerHarga.selectedItem.toString()
        filtered = when (selectedHarga) {
            "Termurah" -> filtered.sortedBy { it.harga?.toIntOrNull() ?: 0 }
            "Termahal" -> filtered.sortedByDescending { it.harga?.toIntOrNull() ?: 0 }
            else -> filtered
        }

        adapter.updateData(filtered)
    }
}
