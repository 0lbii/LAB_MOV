package com.example.quizz_moviles;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddQuestionActivity extends AppCompatActivity {

    EditText qText, c1, c2, c3, c4, imgQ, img1, img2, img3, img4, correct;
    CheckBox swImageQuestion, swImageAnswer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_question);

        qText = findViewById(R.id.add_question_text);

        // CheckBoxes en el layout son CheckBox (no Switch)
        swImageQuestion = findViewById(R.id.add_is_image_question);
        swImageAnswer = findViewById(R.id.add_is_image_answer);

        imgQ = findViewById(R.id.add_question_image_res);

        c1 = findViewById(R.id.add_choice1);
        c2 = findViewById(R.id.add_choice2);
        c3 = findViewById(R.id.add_choice3);
        c4 = findViewById(R.id.add_choice4);

        img1 = findViewById(R.id.add_choice_image1);
        img2 = findViewById(R.id.add_choice_image2);
        img3 = findViewById(R.id.add_choice_image3);
        img4 = findViewById(R.id.add_choice_image4);

        correct = findViewById(R.id.add_correct_answer);

        Button btnSave = findViewById(R.id.button_save_new_question);
        btnSave.setOnClickListener(v -> saveQuestion());

        // Botón de volver a home
        ImageView homeIcon = findViewById(R.id.homeIcon);
        if (homeIcon != null) {
            homeIcon.setOnClickListener(v -> {
                Intent intent = new Intent(AddQuestionActivity.this, homeActivity.class);
                startActivity(intent);
            });
        }
    }

    private void saveQuestion() {
        String questionText = qText.getText().toString().trim();
        if (questionText.isEmpty()) {
            Toast.makeText(this, "Introduce el texto de la pregunta", Toast.LENGTH_SHORT).show();
            return;
        }
        // Lanzamos la inserción en background
        new Thread(() -> {
            try {
                Question q = new Question();
                q.questionText = questionText;
                q.choice1 = c1.getText().toString().trim();
                q.choice2 = c2.getText().toString().trim();
                q.choice3 = c3.getText().toString().trim();
                q.choice4 = c4.getText().toString().trim();

                // Booleanos
                q.isImageQuestion = swImageQuestion.isChecked();
                q.isImageAnswer = swImageAnswer.isChecked();

                // Parsear imagen de la pregunta (puede ser nombre de recurso o número)
                q.questionImageResId = parseDrawableOrZero(imgQ.getText().toString().trim());

                // Parsear imágenes de opciones (si hay)
                q.choiceImage1 = parseDrawableOrZero(img1.getText().toString().trim());
                q.choiceImage2 = parseDrawableOrZero(img2.getText().toString().trim());
                q.choiceImage3 = parseDrawableOrZero(img3.getText().toString().trim());
                q.choiceImage4 = parseDrawableOrZero(img4.getText().toString().trim());

                // Guardar la respuesta correcta:
                // - Si las respuestas son imágenes, el sistema actual espera que correctAnswer
                //   contenga el nombre del recurso (ej. "pearphone"). Indícale al usuario eso en la UI.
                // - Si las respuestas son texto, guardamos la cadena tal cual.
                String correctText = correct.getText().toString().trim();
                if (q.isImageAnswer) {
                    // Si el usuario puso nombre de recurso, normal. Si puso un número, convertimos a entryName
                    if (!correctText.isEmpty()) {
                        // intentar traducir a res id primero
                        int maybeRes = parseDrawableOrZero(correctText);
                        if (maybeRes != 0) {
                            // obtenemos el nombre del recurso y lo guardamos (esto es lo que compara MainActivity)
                            String resName = getResources().getResourceEntryName(maybeRes);
                            q.correctAnswer = resName;
                        } else {
                            // asumimos que ha escrito directamente el nombre (ej. "pearphone")
                            q.correctAnswer = correctText;
                        }
                    } else {
                        // si no pone nada, intentamos inferir: si alguna choiceImage coincide con non-zero, usamos la primera no-nula
                        if (q.choiceImage1 != 0) q.correctAnswer = getResources().getResourceEntryName(q.choiceImage1);
                        else if (q.choiceImage2 != 0) q.correctAnswer = getResources().getResourceEntryName(q.choiceImage2);
                        else if (q.choiceImage3 != 0) q.correctAnswer = getResources().getResourceEntryName(q.choiceImage3);
                        else if (q.choiceImage4 != 0) q.correctAnswer = getResources().getResourceEntryName(q.choiceImage4);
                        else q.correctAnswer = ""; // vacío si no hay info
                    }
                } else {
                    // Respuesta textual: guardamos exactamente el texto que el usuario puso
                    q.correctAnswer = correctText;
                }

                // Inserción en Room (DAO debe tener @Insert)
                DatabaseClient.getInstance(getApplicationContext())
                        .getAppDatabase()
                        .questionDao()
                        .insert(q);

                // Volver al hilo UI para notificar y cerrar Activity
                runOnUiThread(() -> {
                    Toast.makeText(AddQuestionActivity.this, "Pregunta guardada", Toast.LENGTH_SHORT).show();
                    finish();
                });

            } catch (Exception e) {
                e.printStackTrace();
                runOnUiThread(() -> Toast.makeText(AddQuestionActivity.this, "Error al guardar: " + e.getMessage(), Toast.LENGTH_LONG).show());
            }
        }).start();
    }

    /**
     * Convertir un string a un id drawable:
     * - Si el string es un entero parseable -> intenta usarlo como id.
     * - Si no, busca por nombre de recurso drawable (getIdentifier).
     * - Si está vacío o no se encuentra -> 0.
     */
    private int parseDrawableOrZero(String s) {
        if (s == null || s.isEmpty()) return 0;
        // intentar parse int
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException ignored) { }
        // buscar por nombre de recurso (sin extensión)
        int resId = getResources().getIdentifier(s, "drawable", getPackageName());
        return resId; // puede ser 0 si no existe
    }
}
