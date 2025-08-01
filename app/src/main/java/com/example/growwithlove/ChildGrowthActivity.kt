package com.example.growwithlove

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.growwithlove.adapter.ChildAdapter
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.firebase.database.*
import com.example.growwithlove.model.ChildData


class ChildGrowthActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var list: ArrayList<ChildData>
    private lateinit var dbRef: DatabaseReference
    private lateinit var adapter: ChildAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_child_growth)

        recyclerView = findViewById(R.id.recyclerViewChild)
        recyclerView.layoutManager = LinearLayoutManager(this)
        list = ArrayList()

        // Kirim callback ke adapter untuk klik item
        adapter = ChildAdapter(list) { selectedData ->
            // Arahkan ke halaman EditChildActivity
            val intent = Intent(this@ChildGrowthActivity, EditChildActivity::class.java)
            intent.putExtra("id", selectedData.id)
            intent.putExtra("title", selectedData.title)
            intent.putExtra("description", selectedData.description)
            intent.putExtra("date", selectedData.date)
            startActivity(intent)
        }
        recyclerView.adapter = adapter

        // Tombol tambah data anak
        val btnAdd = findViewById<FloatingActionButton>(R.id.fabAddChild)
        btnAdd.setOnClickListener {
            startActivity(Intent(this, AddChildActivity::class.java))
        }

        // Ambil data dari Firebase
        dbRef = FirebaseDatabase.getInstance().getReference("perkembangan_anak")
        dbRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                list.clear()
                if (snapshot.exists()) {
                    for (item in snapshot.children) {
                        val child = item.getValue(ChildData::class.java)
                        child?.let { list.add(it) }
                    }
                    adapter.notifyDataSetChanged()
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@ChildGrowthActivity, "Gagal mengambil data", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
