package com.example.tugas_pertemuan_12

import android.app.Activity
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tugas_pertemuan_12.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val friendList = ArrayList<Friend>()
    private lateinit var adapter: FriendAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = FriendAdapter(friendList)
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        // Tombol Tambah
        binding.btnTambah.setOnClickListener {
            val intent = Intent(this, AddFriendActivity::class.java)
            startActivityForResult(intent, 100)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if(requestCode == 100 && resultCode == Activity.RESULT_OK){
            val nama = data?.getStringExtra("nama") ?: ""
            val sekolah = data?.getStringExtra("sekolah") ?: ""
            val hobi = data?.getStringExtra("hobi") ?: ""

            val friend = Friend(nama, sekolah, hobi)
            friendList.add(friend)
            adapter.notifyDataSetChanged()
        }
    }
}
