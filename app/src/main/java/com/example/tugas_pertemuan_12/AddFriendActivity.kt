package com.example.tugas_pertemuan_12

import android.app.Activity
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.tugas_pertemuan_12.databinding.ActivityAddFriendBinding

class AddFriendActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddFriendBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAddFriendBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSimpan.setOnClickListener {
            val nama = binding.etNama.text.toString()
            val sekolah = binding.etSekolah.text.toString()
            val hobi = binding.etHobi.text.toString()

            val resultIntent = Intent()
            resultIntent.putExtra("nama", nama)
            resultIntent.putExtra("sekolah", sekolah)
            resultIntent.putExtra("hobi", hobi)
            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }
}
