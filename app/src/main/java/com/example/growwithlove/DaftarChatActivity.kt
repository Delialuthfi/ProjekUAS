package com.example.growwithlove

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.growwithlove.model.ChatPreview
import com.google.firebase.database.*

class DaftarChatActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var chatList: ArrayList<ChatPreview>
    private lateinit var dbRef: DatabaseReference
    private lateinit var adapter: DaftarChatAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_daftar_chat)

        recyclerView = findViewById(R.id.recyclerDaftarChat)
        recyclerView.layoutManager = LinearLayoutManager(this)
        chatList = ArrayList()

        adapter = DaftarChatAdapter(chatList) { chat: ChatPreview ->
            if (chat.userName != null && chat.chatId != null) {
                val intent = Intent(this, ChatActivity::class.java)
                intent.putExtra("nama", chat.userName)
                intent.putExtra("jabatan", "User") // default karena kita sebagai dokter
                intent.putExtra("chatId", chat.chatId)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Data chat tidak valid", Toast.LENGTH_SHORT).show()
            }
        }



        recyclerView.adapter = adapter

        dbRef = FirebaseDatabase.getInstance().getReference("chats")
        dbRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                chatList.clear()
                for (chatSnap in snapshot.children) {
                    val chatId = chatSnap.key ?: continue
                    val userName = chatSnap.child("userName").getValue(String::class.java) ?: "User"

                    val preview = ChatPreview(chatId = chatId, userName = userName)
                    chatList.add(preview)
                }
                adapter.notifyDataSetChanged()
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@DaftarChatActivity, "Gagal ambil data", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
