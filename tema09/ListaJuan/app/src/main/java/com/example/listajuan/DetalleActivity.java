
package com.example.listajuan;

import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import com.google.android.material.appbar.MaterialToolbar;

import org.json.JSONException;

import android.view.View;

public class DetalleActivity extends AppCompatActivity {

    public static final String EXTRA_ID = "id";

    private ImageView ivDetalle;
    private TextView tvTituloDetalle;
    private TextView tvPlataformaDetalle;
    private RequestQueue cola;
    private TextView tvError;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detalle);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(systemBars.left, systemBars.top,
                            systemBars.right, systemBars.bottom);

                    return insets;
                });

        // Configuramos la barra superior
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Detalle del videojuego");
        }

        // Obtenemos los elementos del layout
        ivDetalle = findViewById(R.id.ivDetalle);
        tvTituloDetalle = findViewById(R.id.tvTituloDetalle);
        tvPlataformaDetalle = findViewById(R.id.tvPlataformaDetalle);
        tvError = findViewById(R.id.tvError);

        // Recogemos el ID recibido
        int id = getIntent().getIntExtra(EXTRA_ID, -1);

        // Creamos la cola de peticiones
        cola = Volley.newRequestQueue(this);

        // Pedimos el videojuego al servidor
        cargarDetalle(id);
    }

    private void cargarDetalle(int id) {

        // Construimos la URL con el ID
        String url = Uri.parse("http://10.0.2.2/api/ver.php")
                .buildUpon()
                .appendQueryParameter("id", String.valueOf(id))
                .build()
                .toString();

        JsonObjectRequest peticion = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                respuesta -> {

                    try {
                        String titulo = respuesta.getString("titulo");
                        String plataforma = respuesta.getString("plataforma");
                        String imagen = respuesta.getString("imagen");

                        // Mostramos los textos
                        tvTituloDetalle.setText(titulo);
                        tvPlataformaDetalle.setText(plataforma);

                        // Cargamos la imagen con Glide
                        Glide.with(this)
                                .load(imagen)
                                .into(ivDetalle);

                        // Cambiamos el título de la barra
                        if (getSupportActionBar() != null) {
                            getSupportActionBar().setTitle(titulo);
                        }

                    } catch (JSONException e) {
                        Log.e("DetalleActivity", "Error al leer JSON", e);

                        Toast.makeText(this,
                                "Error al obtener los datos",
                                Toast.LENGTH_LONG).show();
                    }
                },
                error -> {
                    Log.e("DetalleActivity", "Error en la petición", error);

                    if (error.networkResponse != null
                            && error.networkResponse.statusCode == 404) {

                        mostrarError("Este videojuego ya no está en el servidor");

                    } else {

                        mostrarError("No se ha podido conectar con el servidor");
                    }
                }
        );

        peticion.setShouldCache(false);
        cola.add(peticion);
    }

    private void mostrarError(String mensaje) {

        ivDetalle.setVisibility(View.GONE);
        tvTituloDetalle.setVisibility(View.GONE);
        tvPlataformaDetalle.setVisibility(View.GONE);

        tvError.setText(mensaje);
        tvError.setVisibility(View.VISIBLE);
    }
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
