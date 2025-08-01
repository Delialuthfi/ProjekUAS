package com.example.growwithlove

import android.os.Bundle
import android.util.Log
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.growwithlove.model.Message
import com.google.firebase.database.*
import java.text.SimpleDateFormat
import java.util.*

class ChatActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var messageInput: EditText
    private lateinit var btnSend: Button
    private lateinit var adapter: ChatAdapter
    private lateinit var chatId: String
    private lateinit var dbRef: DatabaseReference

    private val messages = ArrayList<Message>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat)

        val tvNama = findViewById<TextView>(R.id.tvNamaDokter)
        val tvJabatan = findViewById<TextView>(R.id.tvJabatanDokter)
        recyclerView = findViewById(R.id.recyclerViewChat)
        messageInput = findViewById(R.id.etMessage)
        btnSend = findViewById(R.id.btnSend)

        // Ambil data dari Intent
        val nama = intent.getStringExtra("nama") ?: "User"
        val jabatan = intent.getStringExtra("jabatan") ?: "-"
        chatId = intent.getStringExtra("chatId") ?: ""

        // Logging untuk debugging
        Log.d("ChatActivity", "nama: $nama, jabatan: $jabatan, chatId: $chatId")

        // Jika chatId kosong, hentikan activity
        if (chatId.isEmpty()) {
            Toast.makeText(this, "Chat ID tidak ditemukan", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        tvNama.text = nama
        tvJabatan.text = jabatan

        // Inisialisasi Adapter dengan peran login saat ini
        adapter = ChatAdapter(messages, getCurrentUserRole())
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // Inisialisasi database
        dbRef = FirebaseDatabase.getInstance().getReference("chats/$chatId/messages")

        // Ambil pesan dari Firebase
        dbRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                messages.clear()
                for (snap in snapshot.children) {
                    val msg = snap.getValue(Message::class.java)
                    msg?.let { messages.add(it) }
                }
                adapter.notifyDataSetChanged()
                recyclerView.scrollToPosition(messages.size - 1)
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@ChatActivity, "Gagal ambil pesan", Toast.LENGTH_SHORT).show()
            }
        })

        // Tombol kirim ditekan
        btnSend.setOnClickListener {
            val text = messageInput.text.toString().trim()
            if (text.isNotEmpty()) {
                val time = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Date())
                val message = Message(
                    senderRole = getCurrentUserRole(),
                    text = text,
                    timestamp = time // pastikan field ini sesuai dengan model
                )

                dbRef.push().setValue(message)
                    .addOnSuccessListener { messageInput.text.clear() }
                    .addOnFailureListener {
                        Toast.makeText(this, "Gagal kirim pesan", Toast.LENGTH_SHORT).show()
                    }
            }
        }
    }

    // Ambil peran user saat ini dari SharedPreferences
    private fun getCurrentUserRole(): String {
        val pref = getSharedPreferences("user_pref", MODE_PRIVATE)
        return pref.getString("role", "user") ?: "user"
    }
}
