package com.example.quizz_moviles;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        // --- ENCONTRAR VISTAS ---
        // Solo buscamos la imagen de la casa porque el switch ya no existe en el XML
        ImageView homeIcon = findViewById(R.id.homeIcon);

        // --- LÓGICA DEL ICONO HOME ---
        // Al hacer click, nos lleva a homeActivity
        homeIcon.setOnClickListener(v -> {
            Intent intent = new Intent(SettingsActivity.this, homeActivity.class);
            startActivity(intent);
            finish(); // Cierra esta actividad para que no se acumule en la memoria
        });
    }
}
