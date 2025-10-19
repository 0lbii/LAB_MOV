package com.example.quizz_moviles;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class OptionsAdapter extends RecyclerView.Adapter<OptionsAdapter.ViewHolder> {

   private final List<Integer> optionImages;
    private final Context context;

    public OptionsAdapter(Context context, List<Integer> optionImages) {
        this.context = context;
        this.optionImages = optionImages;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_option, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.optionImageView.setImageResource(optionImages.get(position));
    }

    @Override
    public int getItemCount() {
        return optionImages.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        final ImageView optionImageView;

        public ViewHolder(View itemView) {
            super(itemView);
            optionImageView = itemView.findViewById(R.id.optionImageView);
        }
    }
}
