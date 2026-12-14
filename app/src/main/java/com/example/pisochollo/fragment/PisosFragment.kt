package com.example.pisochollo.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.pisochollo.controller.Controller
import com.example.pisochollo.databinding.FragmentPisosBinding

class PisosFragment : Fragment() {

    private var _binding: FragmentPisosBinding? = null
    val binding get() = _binding!!

    private lateinit var controller: Controller

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPisosBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvPisos.layoutManager = LinearLayoutManager(requireContext())

        controller = Controller(this)
        controller.setAdapter()
        controller.initOnClickListener()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
