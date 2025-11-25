package com.example.quizz_moviles;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {Question.class}, version = 2, exportSchema = false)
public abstract class QuizDatabase extends RoomDatabase {
    public abstract QuestionDao questionDao();
}