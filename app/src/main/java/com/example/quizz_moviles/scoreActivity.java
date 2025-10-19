package com.example.quizz_moviles;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.airbnb.lottie.LottieAnimationView;

import java.util.ArrayList;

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

        homeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(scoreActivity.this, homeActivity.class);
                startActivity(intent);
                finish();
            }
        });

        int score = getIntent().getIntExtra("SCORE", 0);
        @SuppressLint("SetTextI18n") int totalQuestions = getIntent().getIntExtra("TOTAL_QUESTIONS", 0);

        scoreTextView.setText("Punctuacion: " + score + " sobre " + 3*totalQuestions);

        // Crear la lista de preguntas y respuestas
        ArrayList<QuestionItem> questionItems = new ArrayList<>();
        for (int i = 0; i < QuestionAnswer.getNumberQuestions(); i++) {
            String question = QuestionAnswer.getQuestion(i);
            String correctAnswer = QuestionAnswer.getCorrectAnswer(i);
            int questionImageResId = QuestionAnswer.getQuestionImage(i); // Obteniendo la imagen de la pregunta


            // Obtenemos la imagen correcta para esta pregunta
            int correctAnswerImageResId = 0;
            if (QuestionAnswer.isImageAnswer(i)) {
                correctAnswerImageResId = QuestionAnswer.getCorrectChoiceImage(i);
            }

            // Solo pasamos la imagen de la respuesta correcta
            questionItems.add(new QuestionItem("Pregunta " + (i + 1) + ": " + question + "\nRespuesta correcta: " + correctAnswer, questionImageResId, null, correctAnswerImageResId));
        }

        // Configurar el adaptador
        QuestionAdapter adapter = new QuestionAdapter(this, questionItems);
        questionListView.setAdapter(adapter);
    }
}