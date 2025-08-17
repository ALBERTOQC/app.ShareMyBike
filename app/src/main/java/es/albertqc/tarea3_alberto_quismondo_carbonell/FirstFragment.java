package es.albertqc.tarea3_alberto_quismondo_carbonell;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CalendarView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import es.albertqc.tarea3_alberto_quismondo_carbonell.databinding.FragmentFirstBinding;

/* Este fragmento permite seleccionar una fecha mediante un CalendarViewy
 / luego pasar esa fecha a otro fragmento mediante un Bundle.
 */
public class FirstFragment extends Fragment implements CalendarView.OnDateChangeListener, View.OnClickListener{

    private FragmentFirstBinding binding;
    private CalendarView calendario;
    private TextView seleccion;
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {

        binding = FragmentFirstBinding.inflate(inflater, container, false);
        return binding.getRoot(); // Infla la vista del fragmento

    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        //declaraciones de elementos cuando la vista esté creada
        calendario = binding.cvCalendario; // Enlazamos el CalendarView
        seleccion = binding.tvSeleccion; // Enlazamos el TextView para la fecha seleccionada

        calendario.setOnDateChangeListener(this); // Establece el listener para la selección de fecha
        binding.btnBuscar.setOnClickListener(this); // Configura el botón de búsqueda

    }

    @Override
    public void onSelectedDayChange(@NonNull CalendarView calendarView, int year, int month, int day) {

        binding.btnBuscar.setEnabled(true);  // Habilita el botón de búsqueda
        String formattedDate = getString(R.string.stringfecha, day, month + 1, year); // Formatea la fecha
        seleccion.setText(formattedDate); // Muestra la fecha seleccionada
    }

    @Override
    public void onClick(View view) {

        //Pasamos un bundle en la navegación.
        // Pasa la fecha seleccionada al siguiente fragmento
        Bundle bundle = new Bundle();
        bundle.putString("fecha_seleccion", seleccion.getText().toString());


        NavHostFragment.findNavController(FirstFragment.this)
                .navigate(R.id.action_FirstFragment_to_SecondFragment, bundle);
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}