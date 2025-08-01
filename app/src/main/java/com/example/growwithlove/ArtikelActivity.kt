package com.example.growwithlove

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.growwithlove.model.Artikel
import com.google.firebase.database.*

class ArtikelActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var artikelList: ArrayList<Artikel>
    private lateinit var dbRef: DatabaseReference
    private lateinit var adapter: ArtikelAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_artikel)

        recyclerView = findViewById(R.id.recyclerArtikel)
        recyclerView.layoutManager = LinearLayoutManager(this)
        artikelList = ArrayList()

        adapter = ArtikelAdapter(artikelList) { artikel ->
            val intent = Intent(this, DetailArtikelActivity::class.java)
            intent.putExtra("judul", artikel.judul)
            intent.putExtra("isi", artikel.isi)
            startActivity(intent)
        }

        recyclerView.adapter = adapter

        dbRef = FirebaseDatabase.getInstance().getReference("artikel")
        dbRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                artikelList.clear()
                for (snap in snapshot.children) {
                    val artikel = snap.getValue(Artikel::class.java)
                    if (artikel != null) {
                        artikelList.add(artikel)
                    }
                }
                adapter.notifyDataSetChanged()
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@ArtikelActivity, "Gagal ambil artikel", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
