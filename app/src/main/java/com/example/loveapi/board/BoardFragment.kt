package com.example.loveapi.board

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.addCallback
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.viewpager2.widget.ViewPager2
import com.example.loveapi.PrefsManager
import com.example.loveapi.databinding.FragmentBoardBinding
import com.example.loveapi.model.Board
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint // Не забудьте эту аннотацию, чтобы Hilt мог внедрять зависимости
class BoardFragment : Fragment() {

    lateinit var binding: FragmentBoardBinding
    var data = arrayListOf<Board>()

    @Inject // <-- Hilt внедрит экземпляр PrefsManager сюда
    lateinit var prefsManager: PrefsManager

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentBoardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        loadData()
        // Передаем prefsManager в адаптер
        val adapter = BoardAdapter(requireContext(), findNavController(), data, prefsManager)
        binding.viewPager.adapter = adapter

        activity?.onBackPressedDispatcher?.addCallback(viewLifecycleOwner) {
            activity?.finish()
        }

        val dotsIndicator = binding.dotsIndicator
        binding.dotsIndicator.attachTo(binding.viewPager)

        // *** Здесь будем управлять видимостью индикатора ***
        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                // Проверяем, является ли текущая страница последней
                if (position == (binding.viewPager.adapter?.itemCount ?: 0) - 1) {
                    // Если последняя страница, скрываем индикатор
                    dotsIndicator.visibility = View.INVISIBLE
                } else {
                    // Иначе (на любой другой странице), показываем индикатор
                    dotsIndicator.visibility = View.VISIBLE
                }
            }
        })

        binding.textSkip.setOnClickListener {
            prefsManager.saveState() // <-- Теперь используем внедренный prefsManager
            Log.e("ololo", "onViewCreated prefs: ${prefsManager.isShown()}")
            findNavController().navigateUp()
        }
    }

    private fun loadData() {
        data.add(Board("Animation board1.json", "Love[лав]"))
        data.add(Board("Animation board2.json", "Amour[аму́р]"))
        data.add(Board("Animation board3.json", "愛 (あい) [ай]"))
        data.add(Board("Animation board4.json", "حب [хубб]"))
    }
}