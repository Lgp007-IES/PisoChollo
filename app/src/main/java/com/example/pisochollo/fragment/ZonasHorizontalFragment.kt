package com.example.pisochollo.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.pisochollo.adapter.AdapterZona
import com.example.pisochollo.dao.DaoPisos
import com.example.pisochollo.databinding.FragmentZonasHorizontalBinding

class ZonasHorizontalFragment : Fragment() {

    private var _binding: FragmentZonasHorizontalBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentZonasHorizontalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvZonasHorizontal.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)

        val zonas = DaoPisos.myDao.getZonasDestacadas()
        binding.rvZonasHorizontal.adapter = AdapterZona(zonas)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
