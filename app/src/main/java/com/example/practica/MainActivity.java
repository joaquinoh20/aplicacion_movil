package com.example.practica;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnRuta, btnReportar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // conectar botones con el XML
        btnRuta = findViewById(R.id.btnRuta);
        btnReportar = findViewById(R.id.btnReportar);

        // evento botón Buscar Ruta
        btnRuta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(MainActivity.this, "Buscando ruta...", Toast.LENGTH_SHORT).show();
            }
        });

        // evento botón Reportar Zona
        btnReportar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(MainActivity.this, "Zona reportada", Toast.LENGTH_SHORT).show();
            }
        });
    }
}