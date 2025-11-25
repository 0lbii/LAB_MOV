package com.example.quizz_moviles;

import android.content.Context;

import androidx.room.Room;

public class DatabaseClient {

    private static DatabaseClient instance;

    private final QuizDatabase quizDatabase;

    private DatabaseClient(Context ctx) {
        quizDatabase = Room.databaseBuilder(ctx, QuizDatabase.class, "quiz-db")
                .allowMainThreadQueries()
                .build();
    }

    public static synchronized DatabaseClient getInstance(Context ctx) {
        if (instance == null) {
            instance = new DatabaseClient(ctx);
        }
        return instance;
    }

    public QuizDatabase getAppDatabase() {
        return quizDatabase;
    }
}
