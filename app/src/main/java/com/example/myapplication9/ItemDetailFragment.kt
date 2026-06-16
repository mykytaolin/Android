package com.example.myapplication9

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class ItemDetailFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_item_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvItemName = view.findViewById<TextView>(R.id.tvItemName)
        val ivItemImage = view.findViewById<ImageView>(R.id.ivItemImage)
        val btnBackToHome = view.findViewById<Button>(R.id.btnBackToHome)

        val itemName = arguments?.getString("itemName") ?: "Nieznany"
        val itemImage = arguments?.getInt("itemImage") ?: android.R.drawable.ic_menu_gallery

        tvItemName.text = itemName
        ivItemImage.setImageResource(itemImage)

        btnBackToHome.setOnClickListener {
            findNavController().navigateUp()
        }
    }
}