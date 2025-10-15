package com.example.quizz_moviles;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.view.View;
import android.widget.Button;

import com.airbnb.lottie.LottieAnimationView;
public class homeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);


        // Obtener la LottieAnimationView
        LottieAnimationView lottieAnimationView = findViewById(R.id.lottieAnimationView);
        // Controlar la animación
        lottieAnimationView.playAnimation();  // Reproduce la animación


        // Encontrar el botón por su ID
        Button buttonToQuizz = findViewById(R.id.button_toquizz);

        // Configurar el listener del botón
        buttonToQuizz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Redirigir a MainActivity
                Intent intent = new Intent(homeActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });

    }
}