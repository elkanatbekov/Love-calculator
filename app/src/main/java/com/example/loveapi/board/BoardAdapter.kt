package com.example.loveapi.board

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.NavController
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.Adapter
import com.example.loveapi.PrefsManager
import com.example.loveapi.databinding.ItemBoardBinding
import com.example.loveapi.model.Board
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator
import com.tbuonomo.viewpagerdotsindicator.WormDotsIndicator

class BoardAdapter(
    val context: Context,
    val navController: NavController,
    val data: ArrayList<Board>,
    private val prefsManager: PrefsManager // <-- Получаем PrefsManager через конструктор
) : Adapter<BoardAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BoardAdapter.ViewHolder {
        return ViewHolder(
            ItemBoardBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            ),
            prefsManager// <-- Передаем prefsManager в ViewHolder
        )
    }

    override fun onBindViewHolder(holder: BoardAdapter.ViewHolder, position: Int) {
        val item = data[position]
        holder.bind(item, position) // Передаем позицию
        item.lottieFileName?.let {
            holder.binding.lottieView.setAnimation(it)
            holder.binding.lottieView.playAnimation()
        }
    }

    override fun getItemCount(): Int = data.size

    inner class ViewHolder(val binding: ItemBoardBinding, private val prefsManager: PrefsManager) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(board: Board, position: Int) { // Принимаем позицию
            with(binding) {
                tvTitle.text = board.title
                if (position == data.lastIndex) { // Теперь data.lastIndex будет работать
                    startBtn.visibility = View.VISIBLE

                } else {
                    startBtn.visibility = View.INVISIBLE
                }
                startBtn.setOnClickListener {
                    prefsManager.saveState() // <-- Используем внедренный prefsManager
                    navController.navigateUp()
                }
            }
        }
    }
}