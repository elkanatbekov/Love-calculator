package com.example.loveapi.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.loveapi.databinding.FragmentResultBinding

class ResultFragment : Fragment() {

    lateinit var binding: FragmentResultBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentResultBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        with(binding) {
            val bundle = arguments
            if (bundle != null) {
                val nameFirst = bundle.getString("name1")
                val nameSecond = bundle.getString("name2")
                val lovePercentage = bundle.getString("lovePercentage")
                val additionalText = bundle.getString("additionalText")
                firstEt.text = nameFirst
                secondEt.text = nameSecond
                tvLovePercentage.text = lovePercentage
                tvAdditionalText.text = additionalText
            }
            calculateBtn.setOnClickListener {
                findNavController().popBackStack()
            }
        }
    }
}