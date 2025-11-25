package com.example.quizz_moviles;

import android.content.Context;

import java.util.ArrayList;
import java.util.List;

public class InitialDataLoader {

    public static void load(Context context) {

        QuestionDao dao = DatabaseClient.getInstance(context).getAppDatabase().questionDao();

        // Si ya hay datos, no insertar otra vez
        if (!dao.getAll().isEmpty()) return;

        List<Question> list = new ArrayList<>();

        // PREGUNTA 1
        Question q1 = new Question();
        q1.questionText = "¿Cuál es el logotipo característico de iOS?";
        q1.choice1 = "Plátano";
        q1.choice2 = "Brocoli";
        q1.choice3 = "Berenjena";
        q1.choice4 = "Manzana";
        q1.correctAnswer = "Manzana";
        q1.isImageQuestion = false;
        q1.isImageAnswer = false;
        list.add(q1);

        // PREGUNTA 2
        Question q2 = new Question();
        q2.questionText = "¿Cuál de todos es el móvil de iCarly?";
        q2.choiceImage1 = R.drawable.pearphone;
        q2.choiceImage2 = R.drawable.movil1;
        q2.choiceImage3 = R.drawable.movil2;
        q2.choiceImage4 = R.drawable.movil3;
        q2.correctAnswer = "pearphone";
        q2.isImageAnswer = true;
        q2.isImageQuestion = false;
        list.add(q2);

        // PREGUNTA 3
        Question q3 = new Question();
        q3.questionText = "¿Qué tipo de conector es?";
        q3.questionImageResId = R.drawable.conector;
        q3.choice1 = "Conector USB-C";
        q3.choice2 = "Conector HDMI";
        q3.choice3 = "Conector DIN";
        q3.choice4 = "Ninguno de los anteriores";
        q3.correctAnswer = "Conector USB-C";
        q3.isImageQuestion = true;
        list.add(q3);

        // PREGUNTA 4
        Question q4 = new Question();
        q4.questionText = "¿Qué indica este símbolo?";
        q4.questionImageResId = R.drawable.bateria;
        q4.choice1 = "Modo avión activado";
        q4.choice2 = "Teléfono cargando";
        q4.choice3 = "Batería baja";
        q4.choice4 = "Bluetooth conectado";
        q4.correctAnswer = "Teléfono cargando";
        q4.isImageQuestion = true;
        list.add(q4);

        // PREGUNTA 5
        Question q5 = new Question();
        q5.questionText = "¿SO desarrollado por Google?";
        q5.choice1 = "iOS";
        q5.choice2 = "Android";
        q5.choice3 = "HarmonyOS";
        q5.choice4 = "Windows Phone";
        q5.correctAnswer = "Android";
        q5.isImageAnswer = false;
        list.add(q5);

        dao.insertAll(list);
    }
}
