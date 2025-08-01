package com.example.growwithlove

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase
import java.text.SimpleDateFormat
import java.util.*

class AddChildActivity : AppCompatActivity() {

    private lateinit var etTitle: EditText
    private lateinit var etDate: EditText
    private lateinit var etDesc: EditText
    private lateinit var btnSave: Button
    private val calendar = Calendar.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_child)

        etTitle = findViewById(R.id.etTitle)
        etDate = findViewById(R.id.etDate)
        etDesc = findViewById(R.id.etDesc)
        btnSave = findViewById(R.id.btnSaveChild)

        // Tampilkan DatePicker saat klik etDate
        etDate.setOnClickListener {
            val datePicker = DatePickerDialog(
                this,
                { _, year, month, day ->
                    calendar.set(year, month, day)
                    val format = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
                    etDate.setText(format.format(calendar.time))
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            )
            datePicker.show()
        }

        // Simpan data ke Firebase
        btnSave.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val date = etDate.text.toString().trim()
            val desc = etDesc.text.toString().trim()

            if (title.isEmpty() || date.isEmpty() || desc.isEmpty()) {
                Toast.makeText(this, "Semua field harus diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val db = FirebaseDatabase.getInstance().getReference("perkembangan_anak")
            val id = db.push().key

            val data = mapOf(
                "id" to id,
                "title" to title,
                "date" to date,
                "description" to desc
            )

            db.child(id ?: "").setValue(data).addOnSuccessListener {
                Toast.makeText(this, "Data berhasil disimpan", Toast.LENGTH_SHORT).show()
                finish()
            }.addOnFailureListener {
                Toast.makeText(this, "Gagal menyimpan data", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
