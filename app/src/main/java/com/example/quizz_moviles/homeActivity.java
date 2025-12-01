package com.example.quizz_moviles;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Intent;
import android.widget.Button;
import com.airbnb.lottie.LottieAnimationView;
import android.widget.ImageView;

public class homeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

// 1. Busca la Toolbar en tu layout por su ID
        Toolbar toolbar = findViewById(R.id.toolbar);
// 2. Establece la Toolbar como la ActionBar principal de la actividad
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }



        LottieAnimationView lottieAnimationView = findViewById(R.id.lottieAnimationView);
        lottieAnimationView.playAnimation();
        Button buttonToQuizz = findViewById(R.id.button_toquizz);
        buttonToQuizz.setOnClickListener(v -> {
            Intent intent = new Intent(homeActivity.this, MainActivity.class);
            startActivity(intent);
        });

        Button buttonManageQuestion = findViewById(R.id.button_manageQuestion);
        buttonManageQuestion.setOnClickListener(v -> {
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
