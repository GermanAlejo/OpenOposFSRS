package com.german.openoposfsrs.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.german.openoposfsrs.R;
import com.german.openoposfsrs.entity.ClusterEntity;
import com.german.openoposfsrs.entity.ClusterWithTemas;

import java.util.ArrayList;
import java.util.List;


public class ClusterAdapter extends RecyclerView.Adapter<ClusterAdapter.ViewHolder> {

    private final List<ClusterWithTemas> clusterList = new ArrayList<>();

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name;
        RecyclerView temasContainer;
        TemaAdapter temaAdapter;
        ViewHolder(View v) {
            super(v);
            name = v.findViewById(R.id.edit_text);
            temasContainer = v.findViewById(R.id.cluster_temas_list);
            temasContainer.setLayoutManager(new LinearLayoutManager(v.getContext()));
            temasContainer.setNestedScrollingEnabled(false);
            temaAdapter = new TemaAdapter();
            temasContainer.setAdapter(temaAdapter);
        }
    }

    @NonNull
    @Override
    public ClusterAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.cluster_display, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ClusterAdapter.ViewHolder holder, int position) {
        ClusterWithTemas item = clusterList.get(position);
        ClusterEntity cluster = item.getCluster();
        holder.name.setText(cluster.getTitle());
        //holder.temaAdapter.setTemas(clusterList.get(position).getTemas());
        holder.temaAdapter.submitList(item.getTemas());
    }

    public List<ClusterWithTemas> getItems() {
        return clusterList;
    }

    public void setItemsList(List<ClusterWithTemas> itemsList) {
        clusterList.clear();
        clusterList.addAll(itemsList);
    }

    @Override
    public int getItemCount() {
        return clusterList.size();
    }
}
