package com.example.myapplication9

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val radioGroup = view.findViewById<RadioGroup>(R.id.radioGroupItems)
        val btnGoToItem = view.findViewById<Button>(R.id.btnGoToItem)

        btnGoToItem.setOnClickListener {
            val selectedId = radioGroup.checkedRadioButtonId

            if (selectedId != -1) {
                val selectedRadioButton: RadioButton = view.findViewById(selectedId)
                val selectedItem = selectedRadioButton.text.toString()

                val bundle = Bundle().apply {
                    putString("itemName", selectedItem)
                    putInt("itemImage", getImageResource(selectedItem))
                }

                findNavController().navigate(R.id.action_home_to_itemDetail, bundle)
            } else {
                Toast.makeText(requireContext(), "Wybierz przedmiot ", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun getImageResource(itemName: String): Int {
        return when (itemName) {
            "Ołówek" -> R.drawable.pencil
            "Długopis" -> R.drawable.pen
            "Laptop" -> R.drawable.laptop
            "Rower" -> R.drawable.bike
            "Notes" -> R.drawable.notebook
            "Telefon" -> R.drawable.phone
            else -> android.R.drawable.ic_menu_gallery
        }
    }
}