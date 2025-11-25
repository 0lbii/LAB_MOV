package com.example.quizz_moviles;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.airbnb.lottie.LottieAnimationView;

import java.util.List;

public class scoreActivity extends AppCompatActivity {

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_score);

        LottieAnimationView lottieAnimationView = findViewById(R.id.lottieAnimationView);
        lottieAnimationView.playAnimation();

        TextView scoreTextView = findViewById(R.id.scoreTextView);
        ListView questionListView = findViewById(R.id.questionListView);
        ImageView homeButton = findViewById(R.id.homeButton);

        homeButton.setOnClickListener(v -> {
            Intent intent = new Intent(scoreActivity.this, homeActivity.class);
            startActivity(intent);
            finish();
        });

        int score = getIntent().getIntExtra("SCORE", 0);
        int totalQuestions = getIntent().getIntExtra("TOTAL_QUESTIONS", 0);

        // Mostrar puntuación
        scoreTextView.setText("Puntuación: " + score + " de " + (3 * totalQuestions));

        // Recuperar las preguntas desde Room
        List<Question> questions =
                DatabaseClient.getInstance(this)
                        .getAppDatabase()
                        .questionDao()
                        .getAll();

        // Para mostrar texto
        QuestionScoreAdapter adapter = new QuestionScoreAdapter(this, questions);
        questionListView.setAdapter(adapter);
    }
}
