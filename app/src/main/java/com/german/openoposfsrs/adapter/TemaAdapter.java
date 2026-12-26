package com.german.openoposfsrs.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.german.openoposfsrs.R;
import com.german.openoposfsrs.entity.TemaEntity;

import java.util.Objects;

public class TemaAdapter extends ListAdapter<TemaEntity, TemaAdapter.TemaViewHolder> {

    private static final DiffUtil.ItemCallback<TemaEntity> DIFF = new DiffUtil.ItemCallback<>() {
        @Override
        public boolean areItemsTheSame(@NonNull TemaEntity a, @NonNull TemaEntity b) {
            return Objects.equals(a.getUid(), b.getUid());
        }

        @Override
        public boolean areContentsTheSame(@NonNull TemaEntity a, @NonNull TemaEntity b) {
            return a.equals(b);   // requires equals() to compare title, difficulty, etc.
        }
    };

    public TemaAdapter() {
        super(DIFF);
    }

    public static class TemaViewHolder extends RecyclerView.ViewHolder {
        final TextView name;
        final Button easy;

        TemaViewHolder(View v) {
            super(v);
            name = v.findViewById(R.id.edit_text);
            easy = v.findViewById(R.id.difficulty_btn_easy);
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
        holder.name.setText(getItem(position).getTitle());
    }
}