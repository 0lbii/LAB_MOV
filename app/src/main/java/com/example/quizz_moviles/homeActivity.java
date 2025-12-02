package com.example.quizz_moviles;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.widget.Button;

import com.airbnb.lottie.LottieAnimationView;
import android.widget.ImageView;
import androidx.appcompat.widget.Toolbar;

public class homeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);


        Toolbar toolbar = findViewById(R.id.toolbar);


        MusicManager.startMusic(this, R.raw.musica_fondo);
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