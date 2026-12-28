package com.german.openoposfsrs.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.german.openoposfsrs.R;
import com.german.openoposfsrs.entity.ClusterWithTemas;
import com.german.openoposfsrs.utils.Listeners;

import java.util.Objects;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;


public class ClusterAdapter extends ListAdapter<ClusterWithTemas, ClusterAdapter.ViewHolder> {

    private final Listeners.ClusterListener listener;

    private static final DiffUtil.ItemCallback<ClusterWithTemas> DIFF = new DiffUtil.ItemCallback<>() {
        @Override
        public boolean areItemsTheSame(@NonNull ClusterWithTemas a, @NonNull ClusterWithTemas b) {
            return Objects.equals(a.getCluster().getUid(), b.getCluster().getUid());
        }

        @Override
        public boolean areContentsTheSame(@NonNull ClusterWithTemas a, @NonNull ClusterWithTemas b) {
            return Objects.equals(a.getCluster().getTitle(), b.getCluster().getTitle())
                    && Objects.equals(a.getTemas(), b.getTemas());
        }
    };

    public ClusterAdapter(Listeners.ClusterListener listener) {
        super(DIFF);
        this.listener = listener;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        final EditText name;
        final RecyclerView temasContainer;
        final TextView emptyText;
        final TemaAdapter temaAdapter = new TemaAdapter();
        //final Button addTemaBtn;

        ViewHolder(View v) {
            super(v);
            name = v.findViewById(R.id.cluster_text);
            emptyText = v.findViewById(R.id.empty_subject_text);
            temasContainer = v.findViewById(R.id.cluster_temas_list);
            temasContainer.setLayoutManager(new LinearLayoutManager(v.getContext()));
            temasContainer.setNestedScrollingEnabled(false);
            temasContainer.setAdapter(temaAdapter);
            //open cluster view (When we tap we open a new view to edit the cluster)
            v.setOnClickListener(x -> {
                int pos = getBindingAdapterPosition();
                if (pos != RecyclerView.NO_POSITION) {
                    listener.onClusterClicked(getItem(pos).getCluster());
                }
            });
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.cluster_display, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ClusterWithTemas item = getItem(position);
        if(item.getTemas().isEmpty()) {
            holder.temasContainer.setVisibility(GONE);
            holder.emptyText.setVisibility(VISIBLE);
        } else {
            holder.temasContainer.setVisibility(VISIBLE);
            holder.emptyText.setVisibility(GONE);
        }
        holder.name.setText(item.getCluster().getTitle());
        holder.temaAdapter.submitList(item.getTemas());
    }
}
