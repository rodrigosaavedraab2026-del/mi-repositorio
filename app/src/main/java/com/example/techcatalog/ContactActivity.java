package com.example.techcatalog; // Cambia a tu paquete

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ContactActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);

        EditText etName = findViewById(R.id.etName);
        Button btnSend = findViewById(R.id.btnSend);

        btnSend.setOnClickListener(v -> {
            String name = etName.getText().toString();
            if (name.isEmpty()) {
                Toast.makeText(this, "Por favor ingresa tu nombre", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "¡Mensaje enviado, " + name + "!", Toast.LENGTH_LONG).show();
                finish(); // Cierra la pantalla de contacto y vuelve al menú
            }
        });
    }
}