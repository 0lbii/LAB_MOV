package com.example.quizz_moviles;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class loadingHomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loading_home); // Cargar el layout XML de la pantalla de carga

        // Cargar BD en background
        new Thread(() -> {

            // Insertar datos si la tabla está vacía
            InitialDataLoader.load(loadingHomeActivity.this);

            // Recuperar preguntas (solo para asegurar que la BD está lista)
            DatabaseClient.getInstance(this)
                    .getAppDatabase()
                    .questionDao()
                    .getAll();

            // Cuando termine, ir a homeActivity
            runOnUiThread(() -> {
                Intent intent = new Intent(loadingHomeActivity.this, homeActivity.class);
                startActivity(intent);
                finish();
            });

        }).start();
    }
}
