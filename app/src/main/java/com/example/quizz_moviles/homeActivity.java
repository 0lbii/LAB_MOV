package com.example.quizz_moviles;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.widget.Button;

import com.airbnb.lottie.LottieAnimationView;
import android.widget.ImageView;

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
        buttonToQuizz.setOnClickListener(v -> {
            // Redirigir a MainActivity
            Intent intent = new Intent(homeActivity.this, MainActivity.class);
            startActivity(intent);
        });

        Button buttonManageQuestion = findViewById(R.id.button_manageQuestion);

        buttonManageQuestion.setOnClickListener(v -> {
            // Redirigir a la actividad de gestión de preguntas
            Intent intent = new Intent(homeActivity.this, QuestionListActivity.class);
            startActivity(intent);
        });

        Button buttonUserManual = findViewById(R.id.button_user_manual);

        buttonUserManual.setOnClickListener(v -> {
            Intent intent = new Intent(homeActivity.this, UserManualActivity.class);

            startActivity(intent);
        });

        ImageView settingsIcon = findViewById(R.id.settingsIcon);
        settingsIcon.setOnClickListener(v -> {
            Intent intent = new Intent(homeActivity.this, SettingsActivity.class);
            startActivity(intent);
        });




    }
}