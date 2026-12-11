
package com.example.listajuan;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import android.view.View;
import com.google.android.material.progressindicator.CircularProgressIndicator;

public class MainActivity extends AppCompatActivity {

    private static final String URL_LISTAR =
            "http://10.0.2.2/api/listar.php";

    private RequestQueue cola;
    private ArrayList<Videojuego> videojuegos;
    private AdaptadorVideojuegos adaptador;
    private CircularProgressIndicator progreso;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {
                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(systemBars.left, systemBars.top,
                            systemBars.right, systemBars.bottom);

                    return insets;
                });

        // Creamos la lista de videojuegos
        videojuegos = new ArrayList<>();

        // Configuramos el RecyclerView
        RecyclerView rvLista = findViewById(R.id.rvLista);
        rvLista.setLayoutManager(new LinearLayoutManager(this));

        rvLista.addItemDecoration(
                new DividerItemDecoration(
                        this, DividerItemDecoration.VERTICAL));

        adaptador = new AdaptadorVideojuegos(videojuegos);
        rvLista.setAdapter(adaptador);

        progreso = findViewById(R.id.progreso);

        cola = Volley.newRequestQueue(this);

        cargarVideojuegos();
    }

    private void cargarVideojuegos() {

        JsonArrayRequest peticion = new JsonArrayRequest(
                Request.Method.GET,
                URL_LISTAR,
                null,
                respuesta -> {

                    progreso.setVisibility(View.GONE);

                    rellenarLista(respuesta);
                },
                error -> {

                    progreso.setVisibility(View.GONE);

                    Log.e("MainActivity", "Error de conexión", error);

                    Toast.makeText(this,
                            "No se ha podido conectar con el servidor",
                            Toast.LENGTH_LONG).show();
                }
        );

        peticion.setShouldCache(false);

        progreso.setVisibility(View.VISIBLE);

        cola.add(peticion);
    }

    private void rellenarLista(JSONArray array) {

        videojuegos.clear();

        try {
            for (int i = 0; i < array.length(); i++) {

                JSONObject objeto = array.getJSONObject(i);

                videojuegos.add(new Videojuego(
                        objeto.getInt("id"),
                        objeto.getString("titulo"),
                        objeto.getString("plataforma"),
                        objeto.getString("imagen")
                ));
            }

        } catch (JSONException e) {
            Log.e("MainActivity", "Error al leer el JSON", e);

            Toast.makeText(this,
                    "No se han podido leer los datos",
                    Toast.LENGTH_LONG).show();
        }

        adaptador.notifyDataSetChanged();
    }
}
