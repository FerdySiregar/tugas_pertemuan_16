package com.example.tugas_pertemuan_12


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.tugas_pertemuan_12.databinding.ItemFriendBinding

class FriendAdapter(private val list: List<Friend>) : RecyclerView.Adapter<FriendAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemFriendBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemFriendBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val friend = list[position]
        holder.binding.tvNama.text = friend.nama
        holder.binding.tvSekolah.text = friend.sekolah
    }
}
