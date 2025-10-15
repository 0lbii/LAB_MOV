package com.example.quizz_moviles;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

public class loadingHomeActivity extends AppCompatActivity {

    private static final int LOADING_TIME = 3000; // Tiempo de carga de 3 segundos

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loading_home); // Cargar el layout XML de la pantalla de carga

        // Simular la pantalla de carga y luego pasar a la MainActivity
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(loadingHomeActivity.this, homeActivity.class);
                startActivity(intent);
                finish(); // Finalizar la actividad para que no se pueda regresar a ella
            }
        }, LOADING_TIME);
    }
}
