package com.example.myapplication; // Tu paquete correcto

import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.AppCompatActivity;

public class WebActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_web); // Asegúrate de tener activity_web.xml creado

        WebView webView = findViewById(R.id.webView);

        // Recibimos la URL de la pantalla anterior
        String urlRecibida = getIntent().getStringExtra("DIRECCION_WEB");

        // Configuramos el WebView para que abra las páginas dentro de la app
        webView.setWebViewClient(new WebViewClient());

        // Habilitamos JavaScript (muchas webs lo necesitan para funcionar)
        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);

        // Cargamos la URL si no es nula
        if (urlRecibida != null) {
            webView.loadUrl(urlRecibida);
        }
    }
}