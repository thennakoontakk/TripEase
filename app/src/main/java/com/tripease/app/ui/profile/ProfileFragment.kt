package com.tripease.app.ui.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.google.firebase.auth.FirebaseAuth
import com.tripease.app.R
import com.tripease.app.MainActivity
import com.tripease.app.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    private lateinit var auth: FirebaseAuth

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val profileViewModel = ViewModelProvider(this)[ProfileViewModel::class.java]

        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        val root: View = binding.root

        // Initialize Firebase Auth
        auth = FirebaseAuth.getInstance()

        // Check if user is logged in
        val currentUser = auth.currentUser
        if (currentUser == null) {
            // Redirect to login if not logged in
            findNavController().navigate(R.id.action_navigation_profile_to_navigation_login)
        } else {
            // Show user profile details
            binding.textProfile.text = "Welcome, ${currentUser.displayName ?: currentUser.email}!"
            binding.textEmail.text = currentUser.email ?: "No email"
            binding.buttonLogout.visibility = View.VISIBLE
            
            // Set up logout button
            binding.buttonLogout.setOnClickListener {
                auth.signOut()
                Toast.makeText(context, "Logged out successfully", Toast.LENGTH_SHORT).show()
                // Hide bottom navigation bar
                (activity as? MainActivity)?.binding?.navView?.visibility = View.GONE
                // Redirect to login after logout
                findNavController().navigate(R.id.action_navigation_profile_to_navigation_login)
            }
        }

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}