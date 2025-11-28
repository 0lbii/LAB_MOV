package com.example.quizz_moviles;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;

public class QuestionListActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    QuestionListAdapter adapter;
    List<Question> questions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_question_list);

        recyclerView = findViewById(R.id.recyclerQuestions);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        FloatingActionButton fab = findViewById(R.id.fabAdd);
        fab.setOnClickListener(v -> {
            startActivity(new Intent(this, AddQuestionActivity.class));
        });

        // Encontrar la pagina de inicio por ID
        ImageView homeIcon = findViewById(R.id.homeIcon);
        homeIcon.setOnClickListener(v -> {
            Intent intent = new Intent(QuestionListActivity.this, homeActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    private void loadData() {
        new Thread(() -> {
            questions = DatabaseClient.getInstance(this)
                    .getAppDatabase()
                    .questionDao()
                    .getAll();

            runOnUiThread(() -> {
                adapter = new QuestionListAdapter(questions, QuestionListActivity.this);
                recyclerView.setAdapter(adapter);
            });
        }).start();
    }
}
