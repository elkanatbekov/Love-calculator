package com.example.loveapi.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.loveapi.R
import com.example.loveapi.Utils
import com.example.loveapi.databinding.FragmentHomeBinding
import com.example.loveapi.viewModel.LoveViewModel
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class HomeFragment : Fragment() {

    private lateinit var binding: FragmentHomeBinding
    val viewModel: LoveViewModel by viewModels()

    @Inject
    lateinit var utils: Utils

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inflate the layout for this fragment
        binding = FragmentHomeBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initClicker()
    }

    private fun initClicker() {
        with(binding) {
            calculateBtn.setOnClickListener {
                val firstName = firstEt.text.toString()
                val secondName = secondEt.text.toString()

                viewModel.getLiveLoveModel(firstName, secondName).observe(viewLifecycleOwner)
                { loveModel ->
                    val bundle = Bundle()
                    bundle.putString("name1", loveModel.data.name1)
                    bundle.putString("name2", loveModel.data.name2)
                    bundle.putString("lovePercentage", loveModel.data.lovePercentage)
                    bundle.putString("additionalText", loveModel.data.additionalText)
                    val fragment = ResultFragment()
                    fragment.arguments = bundle
                    findNavController().navigate(R.id.resultFragment, bundle)
                }

            }
        }
    }
}