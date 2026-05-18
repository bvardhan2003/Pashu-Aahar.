package com.example.pashuaahar

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import com.example.pashuaahar.databinding.FragmentTipsBinding
import com.example.pashuaahar.databinding.ItemTipBinding

class VetTipsFragment : Fragment() {

    private var _binding: FragmentTipsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTipsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val tips = NutritionCalculator.getOfflineTips()
        binding.recyclerViewTips.adapter = TipsAdapter(tips)
    }

    private inner class TipsAdapter(private val tips: List<VetTip>) : RecyclerView.Adapter<TipsAdapter.TipViewHolder>() {

        inner class TipViewHolder(val itemBinding: ItemTipBinding) : RecyclerView.ViewHolder(itemBinding.root)

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipViewHolder {
            val itemBinding = ItemTipBinding.inflate(LayoutInflater.from(parent.context), parent, false)
            return TipViewHolder(itemBinding)
        }

        override fun onBindViewHolder(holder: TipViewHolder, position: Int) {
            val tip = tips[position]
            holder.itemBinding.tvTipTitle.text = tip.title
            holder.itemBinding.tvTipDescription.text = tip.description
        }

        override fun getItemCount() = tips.size
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
