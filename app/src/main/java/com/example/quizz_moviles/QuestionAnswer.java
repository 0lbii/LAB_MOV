package com.example.quizz_moviles;

public class QuestionAnswer {

    public static String[] questions = {
            "¿Cuál es el logotipo característico de iOS?", // Pregunta 1 (texto)
            "¿Cuál de todos es el móvil de iCarly?", // Pregunta 2 (imagen)
            "question3", // Pregunta 3 (imagen)
            "question4" , // Pregunta 4 (imagen)
            "¿Qué sistema operativo móvil fue desarrollado por Google?"
    };

    public static String[][] choices = {
            // Opciones para la Pregunta 1 (texto)
            {"Plátano", "Brocoli", "Berenjena", "Manzana"},

            // Opciones para la Pregunta 2 (imágenes)
            {"pearphone", "answer2brown", "nswer2green", "nswer2purple"},

            // Opciones para la Pregunta 3 (imágenes)
            {"USB-C", "MicroUSB", "Lightning", "Ninguno de los anteriores"},

            // Opciones para la Pregunta 4 (imágenes)
            {"Modo avión activado", "El teléfono está cargando", "Batería baja", "Bluetooth conectado"},

            // Opciones para la Pregunta 5 (texto)
            {"iOS", "Android", "HarmonyOS", "Windows Phone"}
    };

    public static String[] correctAnswers = {
            "Manzana",
            "pearphone",
            "USB-C",
            "answer412",
            "Android"
    };

    // Métodos para verificar si se trata de una imagen
    public static boolean isImageQuestion(int index) { // Preguntas 3 y 4 son imágenes
        return index == 2 || index == 3;
    }

    public static boolean isImageAnswer(int index) { // Preguntas 2 y 4 las opciones son imágenes
        return index == 1 || index == 3;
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

        switch (index) {
            case 2: return R.drawable.question3; // Reemplaza con la imagen real
            case 3: return R.drawable.question4; // Reemplaza con la imagen real
            default: return 0; // Sin imagen
        }
    }

    public static int getChoiceImage1(int index) {

        switch (index) {
            case 1: return R.drawable.pearphone; // Imagen para opción 1 de la pregunta 2
            case 3: return R.drawable.answer412; // Imagen para opción 1 de la pregunta 4
            default: return 0; // Sin imagen
        }
    }

    public static int getChoiceImage2(int index) {
        switch (index) {
            case 1: return R.drawable.answer2brown; // Imagen para opción 2 de la pregunta 2
            case 3: return R.drawable.answer416; // Imagen para opción 2 de la pregunta 4
            default: return 0;
        }
    }

    public static int getChoiceImage3(int index) {
        switch (index) {
            case 1: return R.drawable.nswer2green; // Imagen para opción 3 de la pregunta 2
            case 3: return R.drawable.answer47; // Imagen para opción 3 de la pregunta 4
            default: return 0;
        }
    }

    public static int getChoiceImage4(int index) {
        switch (index) {
            case 1: return R.drawable.nswer2purple; // Imagen para opción 4 de la pregunta 2
            case 3: return R.drawable.answer48; // Imagen para opción 4 de la pregunta 4
            default: return 0;
        }
    }

    public static int getNumberQuestions (){
        return questions.length;
    }

    public static int getCorrectChoiceImage(int index) {
        String correctAnswer = getCorrectAnswer(index);
        switch (correctAnswer) {
            case "nswer2pink":
                return R.drawable.nswer2pink; // Imagen correcta para la pregunta 2
            case "answer412":
                return R.drawable.answer412; // Imagen correcta para la pregunta 4
            // Añade más casos según sea necesario para otras preguntas
            default:
                return 0; // Sin imagen
        }
    }

    public static int getCorrectAnswerIndex(int index) {
        // Obtenemos la respuesta correcta para la pregunta dada
        String correctAnswer = correctAnswers[index];

        // Recorremos las opciones de respuesta para encontrar el índice de la respuesta correcta
        for (int i = 0; i < choices[index].length; i++) {
            if (choices[index][i].equals(correctAnswer)) {
                return i; // Devolvemos el índice de la respuesta correcta
            }
        }
        return -1; // Si no se encuentra, devolvemos -1 como indicador de error
    }


}
