package com.example.quizz_moviles;

import java.util.List;

public class QuestionItem {
    private final String questionText;
    private final int questionImageResId; // Imagen de la pregunta
    private final List<Integer> optionImages; // Si usas múltiples opciones, puedes eliminar esto si no lo necesitas
    private final int correctAnswerImageResId; // Imagen de la respuesta correcta

    // Constructor para preguntas con imagen de respuesta correcta
    public QuestionItem(String questionText, int questionImageResId, List<Integer> optionImages, int correctAnswerImageResId) {
        this.questionText = questionText;
        this.questionImageResId = questionImageResId;
        this.optionImages = optionImages;
        this.correctAnswerImageResId = correctAnswerImageResId;
    }



    // Getters y setters
    public String getQuestionText() {
        return questionText;
    }

    public int getQuestionImageResId() {
        return questionImageResId;
    }

    public List<Integer> getOptionImages() {
        return optionImages;
    }

    public int getCorrectAnswerImageResId() {
        return correctAnswerImageResId; // Getter para la imagen correcta
    }
}
