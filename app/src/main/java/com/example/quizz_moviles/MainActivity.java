package com.example.quizz_moviles;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.content.Intent;

import java.util.List;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    TextView questionTextView, scoreTextView;
    ImageView questionImageView;
    Button ansA, ansB, ansC, ansD;
    ImageView ansImA, ansImB, ansImC, ansImD;

    int score = 0;
    int currentQuestionIndex = 0;
    String selectedAnswer = "";

    int correctAnswers = 0;
    int wrongAnswers = 0;

    RadioGroup radioGroup;
    RadioButton radio1, radio2, radio3, radio4;

    List<Question> questions;
    int totalQuestions = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Encontrar la pagina de inicio por ID
        ImageView homeIcon = findViewById(R.id.homeIcon);
        homeIcon.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, homeActivity.class);
            startActivity(intent);
        });

        // Views
        questionTextView = findViewById(R.id.question_question);
        questionImageView = findViewById(R.id.question_image);

        ansA = findViewById(R.id.answer_button1);
        ansB = findViewById(R.id.answer_button2);
        ansC = findViewById(R.id.answer_button3);
        ansD = findViewById(R.id.answer_button4);

        ansImA = findViewById(R.id.answer_image1);
        ansImB = findViewById(R.id.answer_image2);
        ansImC = findViewById(R.id.answer_image3);
        ansImD = findViewById(R.id.answer_image4);

        ansA.setOnClickListener(this);
        ansB.setOnClickListener(this);
        ansC.setOnClickListener(this);
        ansD.setOnClickListener(this);

        ansImA.setOnClickListener(this);
        ansImB.setOnClickListener(this);
        ansImC.setOnClickListener(this);
        ansImD.setOnClickListener(this);

        // Radio buttons
        radioGroup = findViewById(R.id.choices_radiogroup);
        radio1 = findViewById(R.id.radio_button1);
        radio2 = findViewById(R.id.radio_button2);
        radio3 = findViewById(R.id.radio_button3);
        radio4 = findViewById(R.id.radio_button4);

        scoreTextView = findViewById(R.id.score_question);

        // Recuperar preguntas desde Room
        new Thread(() -> {

            // Inserta datos solo la primera vez
            InitialDataLoader.load(this);

            // Obtiene las preguntas de Room
            questions = DatabaseClient.getInstance(this)
                    .getAppDatabase()
                    .questionDao()
                    .getAll();

            totalQuestions = questions.size();

            // Vuelve al hilo principal
            runOnUiThread(this::loadQuestion);

        }).start();
    }

    @SuppressLint("SetTextI18n")
    private void loadQuestion() {

        Question q = questions.get(currentQuestionIndex);

        // Title
        TextView titleQuestionsTextView = findViewById(R.id.title_questions);
        titleQuestionsTextView.setText("Pregunta " + (currentQuestionIndex + 1) + "/" + totalQuestions);

        // Question text or image
        if (q.isImageQuestion) {
            questionTextView.setVisibility(View.GONE);
            questionImageView.setVisibility(View.VISIBLE);
            questionImageView.setImageResource(q.questionImageResId);
        } else {
            questionImageView.setVisibility(View.GONE);
            questionTextView.setVisibility(View.VISIBLE);
            questionTextView.setText(q.questionText);
        }

        // Special case: Radio buttons for question 4
        if (currentQuestionIndex == 3) {
            ansA.setVisibility(View.GONE);
            ansB.setVisibility(View.GONE);
            ansC.setVisibility(View.GONE);
            ansD.setVisibility(View.GONE);

            ansImA.setVisibility(View.GONE);
            ansImB.setVisibility(View.GONE);
            ansImC.setVisibility(View.GONE);
            ansImD.setVisibility(View.GONE);

            radioGroup.setVisibility(View.VISIBLE);

            radio1.setText(q.choice1);
            radio2.setText(q.choice2);
            radio3.setText(q.choice3);
            radio4.setText(q.choice4);

            radioGroup.clearCheck();
            return;
        } else {
            radioGroup.setVisibility(View.GONE);
        }

        // Image answers or text answers
        if (q.isImageAnswer) {

            ansA.setVisibility(View.GONE);
            ansB.setVisibility(View.GONE);
            ansC.setVisibility(View.GONE);
            ansD.setVisibility(View.GONE);

            ansImA.setVisibility(View.VISIBLE);
            ansImB.setVisibility(View.VISIBLE);
            ansImC.setVisibility(View.VISIBLE);
            ansImD.setVisibility(View.VISIBLE);

            ansImA.setImageResource(q.choiceImage1);
            ansImB.setImageResource(q.choiceImage2);
            ansImC.setImageResource(q.choiceImage3);
            ansImD.setImageResource(q.choiceImage4);

        } else {

            ansImA.setVisibility(View.GONE);
            ansImB.setVisibility(View.GONE);
            ansImC.setVisibility(View.GONE);
            ansImD.setVisibility(View.GONE);

            ansA.setVisibility(View.VISIBLE);
            ansB.setVisibility(View.VISIBLE);
            ansC.setVisibility(View.VISIBLE);
            ansD.setVisibility(View.VISIBLE);

            ansA.setText(q.choice1);
            ansB.setText(q.choice2);
            ansC.setText(q.choice3);
            ansD.setText(q.choice4);
        }
    }

    @Override
    public void onClick(View view) {

        Question q = questions.get(currentQuestionIndex);

        // Radio button question
        if (currentQuestionIndex == 3) {
            int selectedId = radioGroup.getCheckedRadioButtonId();
            if (selectedId == -1) return;

            RadioButton selectedRadioButton = findViewById(selectedId);
            selectedAnswer = selectedRadioButton.getText().toString();

            checkAnswer(q);
            return;
        }

        // Image answers
        if (q.isImageAnswer) {
            if (view.getId() == R.id.answer_image1) selectedAnswer = getResources().getResourceEntryName(q.choiceImage1);
            if (view.getId() == R.id.answer_image2) selectedAnswer = getResources().getResourceEntryName(q.choiceImage2);
            if (view.getId() == R.id.answer_image3) selectedAnswer = getResources().getResourceEntryName(q.choiceImage3);
            if (view.getId() == R.id.answer_image4) selectedAnswer = getResources().getResourceEntryName(q.choiceImage4);
        } else {
            if (view.getId() == R.id.answer_button1) selectedAnswer = ansA.getText().toString();
            if (view.getId() == R.id.answer_button2) selectedAnswer = ansB.getText().toString();
            if (view.getId() == R.id.answer_button3) selectedAnswer = ansC.getText().toString();
            if (view.getId() == R.id.answer_button4) selectedAnswer = ansD.getText().toString();
        }

        checkAnswer(q);
    }

    private void checkAnswer(Question q) {

        ImageView feedbackImage = findViewById(R.id.feedback_image);

        if (selectedAnswer.equals(q.correctAnswer)) {
            correctAnswers++;
            score += 3;
            feedbackImage.setImageResource(R.drawable.correcto);
        } else {
            wrongAnswers++;
            score -= 2;
            feedbackImage.setImageResource(R.drawable.incorrecto);
        }

        feedbackImage.setVisibility(View.VISIBLE);

        feedbackImage.postDelayed(() -> {
            feedbackImage.setVisibility(View.GONE);

            currentQuestionIndex++;
            updateScoreDisplay();

            if (currentQuestionIndex < totalQuestions) {
                loadQuestion();
            } else {
                showScore();
            }

        }, 1000);
    }

    @SuppressLint("SetTextI18n")
    private void updateScoreDisplay() {
        TextView correctAnswersTextView = findViewById(R.id.correct_answers);
        TextView wrongAnswersTextView = findViewById(R.id.wrong_answers);

        correctAnswersTextView.setText("Aciertos: " + correctAnswers);
        wrongAnswersTextView.setText("Fallos: " + wrongAnswers);
        scoreTextView.setText("Puntuación actual: " + score);
    }

    private void showScore() {
        Intent intent = new Intent(this, scoreActivity.class);
        intent.putExtra("SCORE", score);
        intent.putExtra("TOTAL_QUESTIONS", totalQuestions);
        startActivity(intent);
        finish();
    }
}
