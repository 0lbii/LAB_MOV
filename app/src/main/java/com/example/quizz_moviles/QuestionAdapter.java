package com.example.quizz_moviles;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class QuestionAdapter extends BaseAdapter {

    private final Context context;
    private final List<QuestionItem> questionItems;

    public QuestionAdapter(Context context, List<QuestionItem> questionItems) {
        this.context = context;
        this.questionItems = questionItems;
    }

    @Override
    public int getCount() {
        return questionItems.size();
    }

    @Override
    public Object getItem(int position) {
        return questionItems.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_question, parent, false);
        }

        // Obtener vistas
        TextView questionTextView = convertView.findViewById(R.id.questionTextView);
        ImageView questionImageView = convertView.findViewById(R.id.questionImageView);
        ImageView choiceImageView = convertView.findViewById(R.id.choiceImageView);

        TextView choice1TextView = convertView.findViewById(R.id.choice1TextView);
        TextView choice2TextView = convertView.findViewById(R.id.choice2TextView);
        TextView choice3TextView = convertView.findViewById(R.id.choice3TextView);
        TextView choice4TextView = convertView.findViewById(R.id.choice4TextView);

        // Obtener la pregunta actual
        QuestionItem questionItem = questionItems.get(position);

        // Establecer el texto de la pregunta
        questionTextView.setText(questionItem.getQuestionText());

        // Verificar si la pregunta tiene una imagen
        int questionImageResId = QuestionAnswer.getQuestionImage(position);
        if (questionImageResId != 0) {
            questionImageView.setImageResource(questionImageResId);
            questionImageView.setVisibility(View.VISIBLE);
        } else {
            questionImageView.setVisibility(View.GONE);
        }

        // Mostrar solo la imagen de la respuesta correcta
        int correctAnswerIndex = QuestionAnswer.getCorrectAnswerIndex(position);
        choiceImageView.setVisibility(View.GONE); // Ocultar inicialmente la imagen de elección
        choice1TextView.setVisibility(View.GONE);
        choice2TextView.setVisibility(View.GONE);
        choice3TextView.setVisibility(View.GONE);
        choice4TextView.setVisibility(View.GONE);

        switch (correctAnswerIndex) {
            case 0:
                choiceImageView.setImageResource(QuestionAnswer.getChoiceImage1(position));
                choiceImageView.setVisibility(View.VISIBLE);
                choice1TextView.setVisibility(View.VISIBLE);
                break;
            case 1:
                choiceImageView.setImageResource(QuestionAnswer.getChoiceImage2(position));
                choiceImageView.setVisibility(View.VISIBLE);
                choice2TextView.setVisibility(View.VISIBLE);
                break;
            case 2:
                choiceImageView.setImageResource(QuestionAnswer.getChoiceImage3(position));
                choiceImageView.setVisibility(View.VISIBLE);
                choice3TextView.setVisibility(View.VISIBLE);
                break;
            case 3:
                choiceImageView.setImageResource(QuestionAnswer.getChoiceImage4(position));
                choiceImageView.setVisibility(View.VISIBLE);
                choice4TextView.setVisibility(View.VISIBLE);
                break;
            default:
                // Si no hay imagen correcta, ocultamos el ImageView
                choiceImageView.setVisibility(View.GONE);
                break;
        }

        return convertView;
    }

}
