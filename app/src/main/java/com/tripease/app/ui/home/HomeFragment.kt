package com.tripease.app.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.tripease.app.databinding.FragmentHomeBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.FirebaseApp
import androidx.navigation.fragment.findNavController
import com.tripease.app.R
import android.widget.Toast

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var auth: FirebaseAuth

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val homeViewModel = ViewModelProvider(this)[HomeViewModel::class.java]

        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val root: View = binding.root

        // Initialize Firebase Auth
        FirebaseApp.initializeApp(requireContext())
        auth = FirebaseAuth.getInstance()

        // Set greeting text
        binding.textUsername.text = "Hi, ${auth.currentUser?.displayName ?: "Traveler"}"
        
        // Setup card click listeners
        binding.cardItinerary.setOnClickListener {
            findNavController().navigate(R.id.navigation_trips)
        }
        
        binding.cardNearby.setOnClickListener {
            findNavController().navigate(R.id.navigation_map)
        }
        
        binding.cardSaved.setOnClickListener {
            // Navigate to saved places when implemented
            Toast.makeText(context, "Saved Places feature coming soon", Toast.LENGTH_SHORT).show()
        }
        
        binding.cardDeals.setOnClickListener {
            // Navigate to deals when implemented
            Toast.makeText(context, "Travel Deals feature coming soon", Toast.LENGTH_SHORT).show()
        }

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}