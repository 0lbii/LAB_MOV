package com.example.quizz_moviles;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class QuestionScoreAdapter extends BaseAdapter {

    private final Context context;
    private final List<Question> questions;

    public QuestionScoreAdapter(Context context, List<Question> questions) {
        this.context = context;
        this.questions = questions;
    }

    @Override
    public int getCount() {
        return questions.size();
    }

    @Override
    public Object getItem(int position) {
        return questions.get(position);
    }

    @Override
    public long getItemId(int position) {
        return questions.get(position).id;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_question_score, parent, false);
        }

        TextView questionText = convertView.findViewById(R.id.item_question_text);
        TextView correctAnswerText = convertView.findViewById(R.id.item_correct_answer_text);
        ImageView questionImage = convertView.findViewById(R.id.item_question_image);
        ImageView correctAnswerImage = convertView.findViewById(R.id.item_correct_answer_image);

        Question q = questions.get(position);

        // Texto de la pregunta
        questionText.setText(
                context.getString(R.string.question_number, position + 1, q.questionText)
        );

        // Texto de la respuesta correcta
        correctAnswerText.setText(
                context.getString(R.string.correct_answer, q.correctAnswer)
        );


        // Imagen de la pregunta
        if (q.questionImageResId != 0) {
            questionImage.setVisibility(View.VISIBLE);
            questionImage.setImageResource(q.questionImageResId);
        } else {
            questionImage.setVisibility(View.GONE);
        }

        // Imagen de la respuesta correcta
        if (q.correctAnswerImageResId != 0) {
            correctAnswerImage.setVisibility(View.VISIBLE);
            correctAnswerImage.setImageResource(q.correctAnswerImageResId);
        } else {
            correctAnswerImage.setVisibility(View.GONE);
        }

        return convertView;
    }
}
