package com.example.recyclerview;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class LandScapeAdapter extends RecyclerView.Adapter<LandScapeAdapter.SentaiViewHolder> {

    // Đổi List<Sentai> thành List<LandScape>
    private List<LandScape> listSentai;

    public LandScapeAdapter(List<LandScape> listSentai) {
        this.listSentai = listSentai;
    }

    @NonNull
    @Override
    public SentaiViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.Item_ss, parent, false);
        return new SentaiViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SentaiViewHolder holder, int position) {
        // Đổi kiểu biến sang LandScape
        LandScape sentai = listSentai.get(position);
        holder.imgSentai.setImageResource(sentai.getHinhAnh());
        holder.tvTenSentai.setText(sentai.getTenSentai());
    }

    @Override
    public int getItemCount() {
        return listSentai.size();
    }

    public static class SentaiViewHolder extends RecyclerView.ViewHolder {
        ImageView imgSentai;
        TextView tvTenSentai;

        public SentaiViewHolder(@NonNull View itemView) {
            super(itemView);
            imgSentai = itemView.findViewById(R.id.imgSentai);
            tvTenSentai = itemView.findViewById(R.id.tvTenSentai);
        }
    }
}