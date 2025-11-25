package com.example.quizz_moviles;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface QuestionDao {

    @Insert
    void insertAll(List<Question> questions);

    @Query("SELECT * FROM questions")
    List<Question> getAll();

    @SuppressWarnings("unused")
    @Query("DELETE FROM questions")
    void clear();
}