package com.german.openoposfsrs.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.german.openoposfsrs.R;
import com.german.openoposfsrs.entity.TemaEntity;

import java.util.ArrayList;
import java.util.List;

public class TemaAdapter extends RecyclerView.Adapter<TemaAdapter.ViewHolder> {

    private final List<TemaEntity> temas = new ArrayList<>();

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name;
        LinearLayout btnContainer;
        Button easy;
        ViewHolder(View v) {
            super(v);
            name = v.findViewById(R.id.edit_text);
            btnContainer = v.findViewById(R.id.difficulty_btn_container);
            easy = btnContainer.findViewById(R.id.difficulty_btn_easy);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.tema_display, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.name.setText(temas.get(position).getTitle());
    }

    @Override
    public int getItemCount() {
        return temas.size();
    }

    public void setTemas(List<TemaEntity> newTemas) {
        temas.clear();
        temas.addAll(newTemas);
        notifyDataSetChanged();
    }

    public void addTema(TemaEntity tema) {
        temas.add(tema);
        notifyItemInserted(temas.size() - 1);
    }
}