package com.example.quizz_moviles;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface QuestionDao {

    @Insert
    void insert(Question question);

    @Insert
    void insertAll(List<Question> questions);

    @Update
    void update(Question question);

    @Delete
    void delete(Question question);

// --Commented out by Inspection START (02/12/2025 14:05):
//    @Query("DELETE FROM questions")
//    void clear();
// --Commented out by Inspection STOP (02/12/2025 14:05)

    @Query("SELECT * FROM questions")
    List<Question> getAll();

    @Query("SELECT * FROM questions WHERE id = :id LIMIT 1")
    Question findById(int id);
}