package com.example.usingrecyclerview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class LandScapeAdapter extends RecyclerView.Adapter<LandScapeAdapter.ItemLandHolder> {

    Context context;
    ArrayList<LandScape> lstData;

    public LandScapeAdapter(Context context, ArrayList<LandScape> lstData) {
        this.context = context;
        this.lstData = lstData;
    }

    @NonNull
    @Override
    public ItemLandHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater caibom=LayoutInflater.from(context);
        View vItem=caibom.inflate(R.layout.item_land,parent,false);
        ItemLandHolder viewHolderCreated = new ItemLandHolder(vItem);
        return viewHolderCreated;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemLandHolder holder, int position) {
        LandScape LandScapeHienthi=lstData.get(position);
        String caption=LandScapeHienthi.getLandCation();
        String tenFileAnh=LandScapeHienthi.getLandImageFileName();
        holder.tvCation.setText(caption);
            String packageName=holder.itemView.getContext().getPackageName();
            int imageID=holder.itemView.getResources().getIdentifier(tenFileAnh,"mipmap",packageName);
        holder.ivLandscape.setImageResource(imageID);
    }

    @Override
    public int getItemCount() {
        return lstData.size();
    }

    class ItemLandHolder extends RecyclerView.ViewHolder implements View.OnClickListener{
        TextView tvCation;
        ImageView ivLandscape;
        public ItemLandHolder(@NonNull View itemView) {
            super(itemView);
            tvCation=itemView.findViewById(R.id.textViewCation);
            ivLandscape=itemView.findViewById(R.id.imageViewLand);
            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View v) {
            int viTriDuocClick=getAdapterPosition();
            LandScape phsnTuDuocClick = lstData.get(viTriDuocClick);

            String ten = phsnTuDuocClick.getLandCation();
            String tenFile=phsnTuDuocClick.getLandImageFileName();

            String chuoiThongBao="Ban vua click vao: " + ten;
            Toast.makeText(v.getContext(),chuoiThongBao,Toast.LENGTH_SHORT).show();
        }
    }
}

