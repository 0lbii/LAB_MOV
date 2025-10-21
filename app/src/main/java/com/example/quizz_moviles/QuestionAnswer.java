package com.example.quizz_moviles;

public class QuestionAnswer {

    public static final String[] questions = {
            "¿Cuál es el logotipo característico de iOS?", // Pregunta 1 (texto)
            "¿Cuál de todos es el móvil de iCarly?", // Pregunta 2 (imagen)
            "¿Qué tipo de conector es?", // Pregunta 3 (imagen)
            "¿Qué indica este símbolo?" , // Pregunta 4 (imagen)
            "¿SO desarrollado por Google?" // Pregunta 5 (texto)
    };

    public static final String[][] choices = {
            // Opciones para la Pregunta 1 (texto)
            {"Plátano", "Brocoli", "Berenjena", "Manzana"},

            // Opciones para la Pregunta 2 (imágenes)
            {"pearphone", "movil1", "movil2", "movil3"},

            // Opciones para la Pregunta 3 (texto)
            {"Conector USB-C", "Conector HDMI", "Conector DIN", "Ninguno de los anteriores"},

            // Opciones para la Pregunta 4 (texto)
            {"Modo avión activado", "Teléfono cargando", "Batería baja", "Bluetooth conectado"},

            // Opciones para la Pregunta 5 (texto)
            {"iOS", "Android", "HarmonyOS", "Windows Phone"}
    };

    public static final String[] correctAnswers = {
            "Manzana",
            "pearphone",
            "Conector USB-C",
            "Teléfono cargando",
            "Android"
    };

    // Métodos para verificar si se trata de una imagen
    public static boolean isImageQuestion(int index) { // Preguntas 3 y 4 la pregunta es una imagen
        return index == 2 || index == 3;
    }

    public static boolean isImageAnswer(int index) { // Pregunta 2 las opciones son imágenes
        return index == 1;
    }

    public static String getQuestion(int index) {
        return questions[index];
    }

    public static String getChoice1(int index) {
        return choices[index][0];
    }

    public static String getChoice2(int index) {
        return choices[index][1];
    }

    public static String getChoice3(int index) {
        return choices[index][2];
    }

    public static String getChoice4(int index) {
        return choices[index][3];
    }

    public static String getCorrectAnswer(int index) {
        return correctAnswers[index];
    }

    // Métodos para obtener imágenes
    public static int getQuestionImage(int index) {

        switch (index) { // Reemplaza con la imagen real
            case 2: return R.drawable.conector;
            case 3: return R.drawable.bateria;
            default: return 0; // Sin imagen
        }
    }

    public static int getChoiceImage1(int index) {

        if (index == 1) {
            return R.drawable.pearphone; // Imagen para opción 1 de la pregunta 2
        }
        return 0; // Sin imagen
    }

    public static int getChoiceImage2(int index) {
        return (index == 1) ? R.drawable.movil1 : 0;
    }


    public static int getChoiceImage3(int index) {
        if (index == 1) {
            return R.drawable.movil2; // Imagen para opción 3 de la pregunta 2
        }
        return 0;
    }

    public static int getChoiceImage4(int index) {
        if (index == 1) {
            return R.drawable.movil3; // Imagen para opción 4 de la pregunta 2
        }
        return 0;
    }

    public static int getNumberQuestions (){
        return questions.length;
    }

    public static int getCorrectChoiceImage(int index) {
        String correctAnswer = getCorrectAnswer(index);
        if (correctAnswer.equals("pearphone")) {
            return R.drawable.pearphone; // Imagen correcta para la pregunta 2
        }
        return 0; // Sin imagen
    }

    public static int getCorrectAnswerIndex(int index) {
        // Obtenemos la respuesta correcta para la pregunta dada
        String correctAnswer = correctAnswers[index];

        for (int i = 0; i < choices[index].length; i++) {
            if (choices[index][i].equals(correctAnswer)) {
                return i;
            }
        }
        return -1;
    }


}
