package com.example.myapplication; // Tu paquete correcto

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class SearchActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 1. Si esto sale en rojo: te falta crear el diseño "activity_search.xml" en res/layout/
        setContentView(R.layout.activity_search);

        // 2. Si esto sale en rojo: los IDs de tu XML no se llaman "etUrl" o "btnBuscar"
        EditText etUrl = findViewById(R.id.etUrl);
        Button btnBuscar = findViewById(R.id.btnBuscar);

        // Evento al hacer clic en el botón buscar (Formato clásico sin errores)
        btnBuscar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String url = etUrl.getText().toString().trim();

                if (!url.isEmpty()) {
                    // Autocompletar http:// si el usuario no lo escribe
                    if (!url.startsWith("http://") && !url.startsWith("https://")) {
                        url = "https://" + url;
                    }

                    // 3. Si WebActivity sale en rojo: te falta crear el archivo "WebActivity.java"
                    Intent intent = new Intent(SearchActivity.this, WebActivity.class);
                    intent.putExtra("DIRECCION_WEB", url);
                    startActivity(intent);
                }
            }
        });
    }
}