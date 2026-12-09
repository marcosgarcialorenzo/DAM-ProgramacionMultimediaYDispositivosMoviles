package com.example.practica4;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import com.example.practica4.databinding.FragmentFirstBinding;

public class FirstFragment extends Fragment {

    // Binding generado a partir de fragment_first.xml.
    // Permite acceder a sus vistas desde Java sin usar findViewById.
    private FragmentFirstBinding binding;

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {
        // Infla el XML del fragmento y guarda sus vistas en binding.
        binding = FragmentFirstBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    // Este metodo se ejecuta despues de crear la vista y sirve para programar eventos.
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Al pulsar el boton, Navigation Controller cambia al segundo fragmento.
        binding.buttonFirst.setOnClickListener(v ->
                NavHostFragment.findNavController(FirstFragment.this)
                        .navigate(R.id.action_FirstFragment_to_SecondFragment)
        );
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // Se libera el binding para evitar mantener referencias a una vista destruida.
        binding = null;
    }

}