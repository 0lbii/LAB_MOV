package com.example.quizz_moviles;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EditQuestionActivity extends AppCompatActivity {

    EditText text, c1, c2, c3, c4, imgQ, img1, img2, img3, img4, correct;
    CheckBox swImageQuestion, swImageAnswer;
    Question question;
    int questionId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_question);

        text = findViewById(R.id.editQuestionText);
        c1 = findViewById(R.id.editChoice1);
        c2 = findViewById(R.id.editChoice2);
        c3 = findViewById(R.id.editChoice3);
        c4 = findViewById(R.id.editChoice4);

        swImageQuestion = findViewById(R.id.check_is_image_question);
        swImageAnswer = findViewById(R.id.check_is_image_answer);

        imgQ = findViewById(R.id.edit_question_image_res);
        img1 = findViewById(R.id.edit_choice_image1);
        img2 = findViewById(R.id.edit_choice_image2);
        img3 = findViewById(R.id.edit_choice_image3);
        img4 = findViewById(R.id.edit_choice_image4);

        correct = findViewById(R.id.edit_correct_answer);


        questionId = getIntent().getIntExtra("QUESTION_ID", -1);

        loadData();

        Button btnSave = findViewById(R.id.btnSave);
        btnSave.setOnClickListener(v -> saveChanges());

        Button btnDelete = findViewById(R.id.btnDelete);
        btnDelete.setOnClickListener(v -> deleteQuestion());

        // Botón de volver a home
        ImageView homeIcon = findViewById(R.id.homeIcon);
        homeIcon.setOnClickListener(v -> {
            Intent intent = new Intent(EditQuestionActivity.this, homeActivity.class);
            startActivity(intent);
        });
    }

    private void loadData() {
        new Thread(() -> {
            question = DatabaseClient.getInstance(this)
                    .getAppDatabase()
                    .questionDao()
                    .findById(questionId);

            runOnUiThread(() -> {
                text.setText(question.questionText);
                c1.setText(question.choice1);
                c2.setText(question.choice2);
                c3.setText(question.choice3);
                c4.setText(question.choice4);
                swImageQuestion.setChecked(question.isImageQuestion);
                swImageAnswer.setChecked(question.isImageAnswer);
                if (question.questionImageResId != 0) {
                    ((EditText) findViewById(R.id.edit_question_image_res))
                            .setText(getResources().getResourceEntryName(question.questionImageResId));
                }
                if (question.choiceImage1 != 0) {
                    ((EditText) findViewById(R.id.edit_choice_image1))
                            .setText(getResources().getResourceEntryName(question.choiceImage1));
                }
                if (question.choiceImage2 != 0) {
                    ((EditText) findViewById(R.id.edit_choice_image2))
                            .setText(getResources().getResourceEntryName(question.choiceImage2));
                }
                if (question.choiceImage3 != 0) {
                    ((EditText) findViewById(R.id.edit_choice_image3))
                            .setText(getResources().getResourceEntryName(question.choiceImage3));
                }
                if (question.choiceImage4 != 0) {
                    ((EditText) findViewById(R.id.edit_choice_image4))
                            .setText(getResources().getResourceEntryName(question.choiceImage4));
                }

                // respuesta correcta: si es imagen, mostrar nombre; si texto, mostrar texto
                if (question.isImageAnswer && question.correctAnswer != null) {
                    ((EditText) findViewById(R.id.edit_correct_answer))
                            .setText(question.correctAnswer); // ya guardamos el nombre en add/save
                } else {
                    ((EditText) findViewById(R.id.edit_correct_answer))
                            .setText(question.correctAnswer == null ? "" : question.correctAnswer);
                }
            });
        }).start();
    }

    @SuppressLint("DiscouragedApi")
    private void saveChanges() {
        new Thread(() -> {
            question.questionText = text.getText().toString();
            question.choice1 = c1.getText().toString();
            question.choice2 = c2.getText().toString();
            question.choice3 = c3.getText().toString();
            question.choice4 = c4.getText().toString();
            question.isImageQuestion = swImageQuestion.isChecked();
            question.isImageAnswer = swImageAnswer.isChecked();

            String qImg = imgQ.getText().toString().trim();
            question.questionImageResId = qImg.isEmpty()
                    ? 0
                    : getResources().getIdentifier(qImg, "drawable", getPackageName());

            String i1txt = img1.getText().toString().trim();
            question.choiceImage1 = i1txt.isEmpty()
                    ? 0
                    : getResources().getIdentifier(i1txt, "drawable", getPackageName());

            String i2txt = img2.getText().toString().trim();
            question.choiceImage2 = i2txt.isEmpty()
                    ? 0
                    : getResources().getIdentifier(i2txt, "drawable", getPackageName());

            String i3txt = img3.getText().toString().trim();
            question.choiceImage3 = i3txt.isEmpty()
                    ? 0
                    : getResources().getIdentifier(i3txt, "drawable", getPackageName());

            String i4txt = img4.getText().toString().trim();
            question.choiceImage4 = i4txt.isEmpty()
                    ? 0
                    : getResources().getIdentifier(i4txt, "drawable", getPackageName());

            question.correctAnswer = correct.getText().toString().trim();

            DatabaseClient.getInstance(this)
                    .getAppDatabase()
                    .questionDao()
                    .update(question);

            runOnUiThread(() -> {
                Toast.makeText(EditQuestionActivity.this, "Pregunta modificada correctamente", Toast.LENGTH_SHORT).show();
                finish();
            });

        }).start();
    }

    private void deleteQuestion() {
        new Thread(() -> {
            DatabaseClient.getInstance(this)
                    .getAppDatabase()
                    .questionDao()
                    .delete(question);

            runOnUiThread(() -> {
                Toast.makeText(EditQuestionActivity.this, "Pregunta eliminada", Toast.LENGTH_SHORT).show();
                finish();
            });

        }).start();
    }
}
