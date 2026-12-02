package com.german.openoposfsrs.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.german.openoposfsrs.R;
import com.german.openoposfsrs.entity.TemaEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class TemaAdapter extends ListAdapter<TemaEntity, TemaAdapter.TemaViewHolder> {

    private static final DiffUtil.ItemCallback<TemaEntity> DIFF = new DiffUtil.ItemCallback<>() {
        @Override
        public boolean areItemsTheSame(@NonNull TemaEntity a, @NonNull TemaEntity b) {
            return Objects.equals(a.getUid(), b.getUid());
        }

        @Override
        public boolean areContentsTheSame(@NonNull TemaEntity a, @NonNull TemaEntity b) {
            return a.equals(b);
        }
    };

    private final List<TemaEntity> temas = new ArrayList<>();

    public TemaAdapter() {
        super(DIFF);
    }

    public static class TemaViewHolder extends RecyclerView.ViewHolder {
        TextView name;
        LinearLayout btnContainer;
        Button easy;
        TemaViewHolder(View v) {
            super(v);
            name = v.findViewById(R.id.edit_text);
            btnContainer = v.findViewById(R.id.difficulty_btn_container);
            easy = btnContainer.findViewById(R.id.difficulty_btn_easy);
        }
    }

    @NonNull
    @Override
    public TemaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.tema_display, parent, false);
        return new TemaViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull TemaViewHolder holder, int position) {
        holder.name.setText(temas.get(position).getTitle());
    }

    @Override
    public int getItemCount() {
        return temas.size();
    }

    public void setTemas(List<TemaEntity> newTemas) {
        temas.clear();
        temas.addAll(newTemas);
    }

    public void addTema(TemaEntity tema) {
        temas.add(tema);
        notifyItemInserted(temas.size() - 1);
    }
}