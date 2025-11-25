package com.example.quizz_moviles;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "questions")
public class Question {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String questionText;
    public boolean isImageQuestion;
    public int questionImageResId;

    public String choice1;
    public String choice2;
    public String choice3;
    public String choice4;

    public boolean isImageAnswer;
    public int choiceImage1;
    public int choiceImage2;
    public int choiceImage3;
    public int choiceImage4;

    public String correctAnswer;
    public int correctAnswerImageResId;
}
