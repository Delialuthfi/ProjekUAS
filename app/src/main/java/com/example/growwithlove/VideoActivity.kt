package com.example.growwithlove

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.growwithlove.model.Video
import com.google.firebase.database.*

class VideoActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var videoList: ArrayList<Video>
    private lateinit var dbRef: DatabaseReference
    private lateinit var adapter: VideoAdapter
    private lateinit var tvKosong: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_video)

        Toast.makeText(this, "VideoActivity terbuka", Toast.LENGTH_SHORT).show()

        recyclerView = findViewById(R.id.recyclerVideo)
        recyclerView.layoutManager = LinearLayoutManager(this)
        tvKosong = findViewById(R.id.tvKosong)

        videoList = ArrayList()

        adapter = VideoAdapter(videoList) { video ->
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(video.url))
            startActivity(intent)
        }

        recyclerView.adapter = adapter

        dbRef = FirebaseDatabase.getInstance().getReference("video")
        dbRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                videoList.clear()
                for (snap in snapshot.children) {
                    val video = snap.getValue(Video::class.java)
                    if (video != null) {
                        videoList.add(video)
                    }
                }

                adapter.notifyDataSetChanged()

                // Cek apakah kosong
                if (videoList.isEmpty()) {
                    recyclerView.visibility = View.GONE
                    tvKosong.visibility = View.VISIBLE
                } else {
                    recyclerView.visibility = View.VISIBLE
                    tvKosong.visibility = View.GONE
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@VideoActivity, "Gagal ambil video", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
