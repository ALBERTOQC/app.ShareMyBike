package es.albertqc.tarea3_alberto_quismondo_carbonell;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;


import java.util.List;

import es.albertqc.tarea3_alberto_quismondo_carbonell.databinding.FragmentSecondBinding;

public class SecondFragment extends Fragment {

    private FragmentSecondBinding binding;

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {

        binding = FragmentSecondBinding.inflate(inflater, container, false);
        return binding.getRoot();

    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        // Obtén la lista de bicicletas
        List<BikesContent.Bike> bikeList = BikesContent.ITEMS;

        // Fecha seleccionada que puedes obtenerla de argumentos o establecerla directamente
        String fechaSeleccion = BikesContent.selectedDate != null
                ? BikesContent.selectedDate
                : "Fecha no especificada";

        // Configura el RecyclerView
        MyItemRecyclerViewAdapter adapter = new MyItemRecyclerViewAdapter(bikeList, fechaSeleccion);
        binding.lista.setLayoutManager(new LinearLayoutManager(getContext())); // Configura el layout manager
        binding.lista.setAdapter(adapter); // Asigna el adaptador
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}