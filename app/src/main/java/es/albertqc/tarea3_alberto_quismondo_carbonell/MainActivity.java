package es.albertqc.tarea3_alberto_quismondo_carbonell;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import es.albertqc.tarea3_alberto_quismondo_carbonell.databinding.ActivityMainBinding;

/*
* Esta actividad gestiona varias funcionalidades de la interfaz de usuario:
* Ubicación : Se define la latitud y longitud para abrir la aplicación de Google Maps
* con una URI geo:al presionar un botón.
* Envío de correo electrónico : Permite enviar un correo electrónico a una dirección configurada
* en el EditTextoa una dirección predeterminada (en este caso admin.sharemybike@gmail.com).
* Iniciar sesión : Al presionar un botón, se inicia la actividad BikeActivity.
 */
public class MainActivity extends AppCompatActivity {
    //dirección postal de ubicación
    private String latitud = "39.95";
    private String longitud = "-4.98";

    ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        //utilizamos la vinculacion de vistas
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view= binding.getRoot();
        setContentView(view);
        // esto que pone la app por defecto es para manejar los margenes con el sistema de barras
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //programamos el intent para cuando se pulse el boton de ubicacion
        ImageButton botonUbicacion = binding.ubicacion;
        botonUbicacion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent();
                //1.Acción: ver el contenido
                intent.setAction(Intent.ACTION_VIEW);
                //2. Data: posicion geografica
                String geoUri = "geo:" + latitud + "," + longitud;
                intent.setData(Uri.parse(geoUri));

                // Especificar el paquete de Google Maps
                intent.setPackage("com.google.android.apps.maps");

                // Verificar si Google Maps está instalado
                if (intent.resolveActivity(getPackageManager()) != null) {
                    startActivity(intent);
                } else {
                    // Sugerir instalar Google Maps
                    Intent playIntent = new Intent(Intent.ACTION_VIEW,
                            Uri.parse("market://details?id=com.google.android.apps.maps"));
                    startActivity(playIntent);
                }
            }
        });

        // Botón para enviar un correo
        ImageButton botonmail = binding.mail;
        botonmail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent();
                Intent chooser = null;

                intent.setAction(Intent.ACTION_SEND); // Acción para enviar un correo

                String sEmail = binding.correoelec.getText().toString();  // Obtiene el correo
                String uriEmail = "mailto:";
                intent.setData(Uri.parse(uriEmail));

                String[] destinos = {sEmail, "admin.sharemybike@gmail.com"}; // Destinatarios del correo

                //3. Agrega los extras
                intent.putExtra(Intent.EXTRA_EMAIL, destinos);
                intent.putExtra(Intent.EXTRA_SUBJECT, "Saludos de ShareMyBike");
                intent.putExtra(Intent.EXTRA_TEXT, "¡Hola, qué tal estás!");

                intent.setType("message/rfc822");
                chooser = intent.createChooser(intent, "Enviar Email");

                startActivity(chooser);
            }
        });

        //boton login que arranca la actividad BikeActivity
        Button botonLogin= binding.btnLogin;
        botonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), BikeActivity.class);
                startActivity(intent);
            }
        });
    }
}