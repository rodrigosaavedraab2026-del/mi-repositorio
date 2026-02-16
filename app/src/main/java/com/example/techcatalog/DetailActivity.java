package com.example.techcatalog; // Cambia a tu paquete

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        TextView tvName = findViewById(R.id.tvDetailName);
        TextView tvPrice = findViewById(R.id.tvDetailPrice);
        TextView tvDesc = findViewById(R.id.tvDetailDesc);

        // Recibimos los datos de la MainActivity
        String name = getIntent().getStringExtra("NAME");
        String price = getIntent().getStringExtra("PRICE");
        String desc = getIntent().getStringExtra("DESC");

        // Mostramos los datos
        if (name != null) {
            tvName.setText(name);
            tvPrice.setText(price);
            tvDesc.setText(desc);
        }
    }
}