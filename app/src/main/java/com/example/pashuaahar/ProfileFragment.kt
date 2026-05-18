package com.example.pashuaahar

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.edit
import androidx.fragment.app.Fragment
import com.example.pashuaahar.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        loadSavedProfile()

        binding.btnGenerateRecipe.setOnClickListener {
            val breed = binding.etBreed.text.toString()
            val weightStr = binding.etWeight.text.toString()
            val yieldStr = binding.etYield.text.toString()

            if (breed.isBlank() || weightStr.isBlank() || yieldStr.isBlank()) {
                Toast.makeText(requireContext(), getString(R.string.msg_fill_all), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val profile = CowProfile(
                breed = breed,
                weightKg = weightStr.toDoubleOrNull() ?: 0.0,
                targetYieldLiters = yieldStr.toDoubleOrNull() ?: 0.0
            )

            saveProfile(profile)
            displayRecipe(profile)
        }
    }

    private fun displayRecipe(profile: CowProfile) {
        val recipe = NutritionCalculator.calculateRecipe(profile)
        binding.tvRecipeResult.text = recipe.toString()
        binding.cardRecipe.visibility = View.VISIBLE
    }

    private fun saveProfile(profile: CowProfile) {
        val sharedPref = requireActivity().getPreferences(Context.MODE_PRIVATE) ?: return
        sharedPref.edit {
            putString("breed", profile.breed)
            putFloat("weight", profile.weightKg.toFloat())
            putFloat("yield", profile.targetYieldLiters.toFloat())
        }
    }

    private fun loadSavedProfile() {
        val sharedPref = requireActivity().getPreferences(Context.MODE_PRIVATE) ?: return
        val breed = sharedPref.getString("breed", null)
        val weight = sharedPref.getFloat("weight", 0f)
        val yield = sharedPref.getFloat("yield", 0f)

        if (breed != null) {
            binding.etBreed.setText(breed)
            binding.etWeight.setText(weight.toString())
            binding.etYield.setText(yield.toString())
            
            val profile = CowProfile(breed, weight.toDouble(), yield.toDouble())
            displayRecipe(profile)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
