package com.example.newactiviti4

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class ClientesFragment : Fragment(R.layout.fragment_clientes) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnDetalle = view.findViewById<Button>(R.id.btn_detalle)
        btnDetalle.setOnClickListener {
            findNavController().navigate(R.id.action_clientes_to_detalle)
        }
    }
}
