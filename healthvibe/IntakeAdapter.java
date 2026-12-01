package com.example.healthvibe;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class IntakeAdapter extends RecyclerView.Adapter<IntakeAdapter.IntakeViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(IntakeItem item);
    }

    private final List<IntakeItem> intakeList;
    private final OnItemClickListener listener;

    public IntakeAdapter(List<IntakeItem> intakeList, OnItemClickListener listener) {
        this.intakeList = intakeList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public IntakeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_intake, parent, false);
        return new IntakeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull IntakeViewHolder holder, int position) {
        IntakeItem item = intakeList.get(position);
        holder.tvTitle.setText(item.getTitle());
        holder.tvSubtitle.setText(item.getCategory() + " • " + item.getTimeStamp());
        holder.tvBadge.setText(item.getUnitLabel());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(item);
            }
        });
    }

    @Override
    public int getItemCount() {
        return intakeList.size();
    }

    static class IntakeViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvSubtitle, tvBadge;

        public IntakeViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvItemTitle);
            tvSubtitle = itemView.findViewById(R.id.tvItemSubtitle);
            tvBadge = itemView.findViewById(R.id.tvItemBadge);
        }
    }
}
