package es.albertqc.tarea3_alberto_quismondo_carbonell;

import android.os.Bundle;

import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;

import android.view.View;

import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import es.albertqc.tarea3_alberto_quismondo_carbonell.databinding.ActivityBikeBinding;

/* gestiona la interfaz principal donde se muestra la lista de bicicletas.
/ Carga la lista desde un archivo JSON y establece la navegación mediante un NavController.
/ Utiliza un AppBarConfigurationpara gestionar la barra de navegación.
 */
public class BikeActivity extends AppCompatActivity {

    private AppBarConfiguration appBarConfiguration;
    private ActivityBikeBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityBikeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());  // Se infla la vista de la actividad

        setSupportActionBar(binding.toolbar); // Se configura la barra de acción

        // Configura el controlador de navegación
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_bike);
        appBarConfiguration = new AppBarConfiguration.Builder(navController.getGraph()).build();
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);

        //Cargamos la lista de bicicletas que tendremos que manipular en el ViewHolder
        // Carga las bicicletas desde el JSON
        BikesContent.loadBikesFromJSON(this);

    }

    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_bike);
        return NavigationUI.navigateUp(navController, appBarConfiguration)
                || super.onSupportNavigateUp();
    }
}