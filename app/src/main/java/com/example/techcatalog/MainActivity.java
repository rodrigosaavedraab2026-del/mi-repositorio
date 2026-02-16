package com.example.techcatalog; // Cambia a tu paquete

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private List<Product> productList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Configurar la lista de productos simulados
        productList = new ArrayList<>();
        productList.add(new Product("Laptop Pro X", "Procesador i9, 32GB RAM, 1TB SSD. Ideal para programadores.", "$1500"));
        productList.add(new Product("Smartphone Z", "Pantalla OLED 6.5', Cámara 108MP, Batería 5000mAh.", "$800"));
        productList.add(new Product("Audífonos NoiseCancel", "Cancelación de ruido activa, 30h de batería, Bluetooth 5.2.", "$250"));
        productList.add(new Product("Monitor UltraWide", "34 pulgadas, 144Hz, 1ms respuesta. Para gaming extremo.", "$450"));

        ListView listView = findViewById(R.id.listViewProducts);

        // 2. Crear un adaptador personalizado sencillo
        ArrayAdapter<Product> adapter = new ArrayAdapter<Product>(this, R.layout.item_product, productList) {
            @NonNull
            @Override
            public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                if (convertView == null) {
                    convertView = getLayoutInflater().inflate(R.layout.item_product, parent, false);
                }
                Product currentProduct = productList.get(position);
                TextView name = convertView.findViewById(R.id.tvItemName);
                TextView price = convertView.findViewById(R.id.tvItemPrice);

                name.setText(currentProduct.getName());
                price.setText(currentProduct.getPrice());
                return convertView;
            }
        };
        listView.setAdapter(adapter);

        // 3. Navegación a la pantalla de Detalles (Pasando datos)
        listView.setOnItemClickListener((parent, view, position, id) -> {
            Product selected = productList.get(position);
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra("NAME", selected.getName());
            intent.putExtra("DESC", selected.getDescription());
            intent.putExtra("PRICE", selected.getPrice());
            startActivity(intent);
        });

        // 4. Navegación a Contacto
        Button btnContact = findViewById(R.id.btnGoToContact);
        btnContact.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, ContactActivity.class)));
    }
}