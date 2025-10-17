package com.example.quizz_moviles;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.content.Intent;


public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    TextView questionTextView, scoreTextView;
    ImageView questionImageView;
    Button ansA, ansB, ansC, ansD;
    ImageView ansImA, ansImB, ansImC, ansImD;

    int score = 0; // Puntuación inicial en 0
    int totalQuestions = QuestionAnswer.getNumberQuestions();
    int currentQuestionIndex = 0;
    String selectedAnswer = "";

    int correctAnswers = 0;
    int wrongAnswers = 0;

    RadioGroup radioGroup;
    RadioButton radio1, radio2, radio3, radio4;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Encontrar la ImageView por ID
        ImageView homeIcon = findViewById(R.id.homeIcon);
        // Configurar el OnClickListener para redirigir a homeActivity
        homeIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Redirigir a homeActivity
                Intent intent = new Intent(MainActivity.this, homeActivity.class);
                startActivity(intent);
            }
        });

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

        // Establecer OnClickListener para los botones de texto
        ansA.setOnClickListener(this);
        ansB.setOnClickListener(this);
        ansC.setOnClickListener(this);
        ansD.setOnClickListener(this);

        // Establecer OnClickListener para las opciones de imagen
        ansImA.setOnClickListener(this);
        ansImB.setOnClickListener(this);
        ansImC.setOnClickListener(this);
        ansImD.setOnClickListener(this);

        // Para las opciones de radio button
        radioGroup = findViewById(R.id.choices_radiogroup);
        radio1 = findViewById(R.id.radio_button1);
        radio2 = findViewById(R.id.radio_button2);
        radio3 = findViewById(R.id.radio_button3);
        radio4 = findViewById(R.id.radio_button4);


        scoreTextView = findViewById(R.id.score_question);

        loadQuestion();
    }

    private void loadQuestion() {
        // Actualizar el título de la pregunta
        TextView titleQuestionsTextView = findViewById(R.id.title_questions);
        titleQuestionsTextView.setText("Pregunta " + (currentQuestionIndex + 1) + "/" + totalQuestions);

        // Mostrar texto o imagen de la pregunta
        if (QuestionAnswer.isImageQuestion(currentQuestionIndex)) {
            questionTextView.setVisibility(View.GONE);
            questionImageView.setVisibility(View.VISIBLE);
            questionImageView.setImageResource(QuestionAnswer.getQuestionImage(currentQuestionIndex));
        } else {
            questionImageView.setVisibility(View.GONE);
            questionTextView.setVisibility(View.VISIBLE);
            questionTextView.setText(QuestionAnswer.getQuestion(currentQuestionIndex));
        }

        // Mostrar RadioButtons solo en la pregunta 4 (índice 3)
        if (currentQuestionIndex == 3) {
            // Ocultar botones normales
            ansA.setVisibility(View.GONE);
            ansB.setVisibility(View.GONE);
            ansC.setVisibility(View.GONE);
            ansD.setVisibility(View.GONE);

            // Ocultar las imágenes de respuesta si estaban visibles
            ansImA.setVisibility(View.GONE);
            ansImB.setVisibility(View.GONE);
            ansImC.setVisibility(View.GONE);
            ansImD.setVisibility(View.GONE);

            // Mostrar RadioGroup
            radioGroup.setVisibility(View.VISIBLE);

            // Asignar textos a los RadioButtons
            radio1.setText(QuestionAnswer.getChoice1(currentQuestionIndex));
            radio2.setText(QuestionAnswer.getChoice2(currentQuestionIndex));
            radio3.setText(QuestionAnswer.getChoice3(currentQuestionIndex));
            radio4.setText(QuestionAnswer.getChoice4(currentQuestionIndex));

            // Desmarcar cualquier selección previa
            radioGroup.clearCheck();
            return; // salir del metodo, no seguir con el resto
        } else {
            // Ocultar RadioButtons en las demás preguntas
            radioGroup.setVisibility(View.GONE);
        }

        // Mostrar imágenes o botones de texto según el tipo de respuesta
        if (QuestionAnswer.isImageAnswer(currentQuestionIndex)) {
            ansA.setVisibility(View.GONE);
            ansB.setVisibility(View.GONE);
            ansC.setVisibility(View.GONE);
            ansD.setVisibility(View.GONE);

            ansImA.setVisibility(View.VISIBLE);
            ansImB.setVisibility(View.VISIBLE);
            ansImC.setVisibility(View.VISIBLE);
            ansImD.setVisibility(View.VISIBLE);

            ansImA.setImageResource(QuestionAnswer.getChoiceImage1(currentQuestionIndex));
            ansImB.setImageResource(QuestionAnswer.getChoiceImage2(currentQuestionIndex));
            ansImC.setImageResource(QuestionAnswer.getChoiceImage3(currentQuestionIndex));
            ansImD.setImageResource(QuestionAnswer.getChoiceImage4(currentQuestionIndex));
        } else {
            ansImA.setVisibility(View.GONE);
            ansImB.setVisibility(View.GONE);
            ansImC.setVisibility(View.GONE);
            ansImD.setVisibility(View.GONE);

            ansA.setVisibility(View.VISIBLE);
            ansB.setVisibility(View.VISIBLE);
            ansC.setVisibility(View.VISIBLE);
            ansD.setVisibility(View.VISIBLE);

            ansA.setText(QuestionAnswer.getChoice1(currentQuestionIndex));
            ansB.setText(QuestionAnswer.getChoice2(currentQuestionIndex));
            ansC.setText(QuestionAnswer.getChoice3(currentQuestionIndex));
            ansD.setText(QuestionAnswer.getChoice4(currentQuestionIndex));
        }
    }

    @Override
    public void onClick(View view) {
        // Pregunta 4 con RadioButtons
        if (currentQuestionIndex == 3) {
            int selectedId = radioGroup.getCheckedRadioButtonId();

            if (selectedId == -1) {
                // No se ha seleccionado nada, no hacemos nada
                return;
            }

            RadioButton selectedRadioButton = findViewById(selectedId);
            selectedAnswer = selectedRadioButton.getText().toString();

            checkAnswer();
            return; // salimos del metodo, no seguimos con los demás casos
        }

        // Si la pregunta usa imágenes como respuestas
        if (QuestionAnswer.isImageAnswer(currentQuestionIndex)) {
            if (view.getId() == R.id.answer_image1) {
                selectedAnswer = String.valueOf(QuestionAnswer.getChoiceImage1(currentQuestionIndex));
            } else if (view.getId() == R.id.answer_image2) {
                selectedAnswer = String.valueOf(QuestionAnswer.getChoiceImage2(currentQuestionIndex));
            } else if (view.getId() == R.id.answer_image3) {
                selectedAnswer = String.valueOf(QuestionAnswer.getChoiceImage3(currentQuestionIndex));
            } else if (view.getId() == R.id.answer_image4) {
                selectedAnswer = String.valueOf(QuestionAnswer.getChoiceImage4(currentQuestionIndex));
            }
        }
        // Si la pregunta usa botones de texto normales
        else {
            if (view.getId() == R.id.answer_button1) {
                selectedAnswer = ansA.getText().toString();
            } else if (view.getId() == R.id.answer_button2) {
                selectedAnswer = ansB.getText().toString();
            } else if (view.getId() == R.id.answer_button3) {
                selectedAnswer = ansC.getText().toString();
            } else if (view.getId() == R.id.answer_button4) {
                selectedAnswer = ansD.getText().toString();
            }
        }

        checkAnswer();
    }


    private void checkAnswer() {
        String correctAnswer = QuestionAnswer.getCorrectAnswer(currentQuestionIndex);
        ImageView feedbackImage = findViewById(R.id.feedback_image); // Referencia al ImageView del feedback

        if (QuestionAnswer.isImageAnswer(currentQuestionIndex)) {
            if (selectedAnswer.equals(String.valueOf(QuestionAnswer.getChoiceImage1(currentQuestionIndex)))) {
                selectedAnswer = getResources().getResourceEntryName(QuestionAnswer.getChoiceImage1(currentQuestionIndex));
            } else if (selectedAnswer.equals(String.valueOf(QuestionAnswer.getChoiceImage2(currentQuestionIndex)))) {
                selectedAnswer = getResources().getResourceEntryName(QuestionAnswer.getChoiceImage2(currentQuestionIndex));
            } else if (selectedAnswer.equals(String.valueOf(QuestionAnswer.getChoiceImage3(currentQuestionIndex)))) {
                selectedAnswer = getResources().getResourceEntryName(QuestionAnswer.getChoiceImage3(currentQuestionIndex));
            } else if (selectedAnswer.equals(String.valueOf(QuestionAnswer.getChoiceImage4(currentQuestionIndex)))) {
                selectedAnswer = getResources().getResourceEntryName(QuestionAnswer.getChoiceImage4(currentQuestionIndex));
            }
        }

        // Verificar si la respuesta es correcta
        if (selectedAnswer.equals(correctAnswer)) {
            correctAnswers++; // Incrementar aciertos
            score += 3; // Sumar 3 puntos por acierto
            feedbackImage.setImageResource(R.drawable.correcto); // Mostrar la imagen al acertar
        } else {
            wrongAnswers++; // Incrementar fallos
            score -= 2; // Restar 2 puntos por fallo
            feedbackImage.setImageResource(R.drawable.incorrecto); // Mostrar la imagen al fallar
        }

        // Mostrar la imagen de feedback
        feedbackImage.setVisibility(View.VISIBLE);

        // Esperar un momento antes de cargar la siguiente pregunta
        feedbackImage.postDelayed(() -> {
            feedbackImage.setVisibility(View.GONE); // Ocultar la imagen después de un tiempo

            // Cargar la siguiente pregunta si quedan preguntas
            currentQuestionIndex++;
            updateScoreDisplay();

            if (currentQuestionIndex < totalQuestions) {
                loadQuestion();
            } else {
                showScore();
            }
        }, 1000); // 1 segundos de retraso
    }


    private void updateScoreDisplay() {
        TextView correctAnswersTextView = findViewById(R.id.correct_answers);
        TextView wrongAnswersTextView = findViewById(R.id.wrong_answers);

        // Actualizar el texto de los aciertos y fallos
        correctAnswersTextView.setText("Aciertos: " + correctAnswers);
        wrongAnswersTextView.setText("Fallos: " + wrongAnswers);
        // Actualizar el texto de la puntuación actual
        scoreTextView.setText("Puntuación actual: " + score);
    }

    private void showScore() {
        // Crear un Intent para iniciar la actividad de puntuación
        Intent intent = new Intent(this, scoreActivity.class);

        // Agregar los datos de la puntuación y total de preguntas al Intent
        intent.putExtra("SCORE", score);
        intent.putExtra("TOTAL_QUESTIONS", totalQuestions);

        // Iniciar la actividad de puntuación
        startActivity(intent);

        // Finalizar la actividad actual (opcional)
        finish();
    }

}
