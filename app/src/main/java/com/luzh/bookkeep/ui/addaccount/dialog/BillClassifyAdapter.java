package com.luzh.bookkeep.ui.addaccount.dialog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.luzh.bookkeep.R;
import com.luzh.bookkeep.entity.BillClassTypeEntity;

import java.util.List;

public class BillClassifyAdapter extends RecyclerView.Adapter<BillClassifyAdapter.ViewHolder> {
    private List<BillClassTypeEntity> dataList;
    private BillClassTypeAdapter.OnItemClickListener listener;

    public BillClassifyAdapter(List<BillClassTypeEntity> dataList, BillClassTypeAdapter.OnItemClickListener listener) {
        this.dataList = dataList;
        this.listener = listener;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_bill_classify, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        BillClassTypeEntity item = dataList.get(position);
        holder.txtName.setText(item.billName);

//        int iconRes = holder.itemView.getContext().getResources()
//                .getIdentifier(item.getClassifyIcon().replace(".png", ""),
//                        "drawable", holder.itemView.getContext().getPackageName());
//        holder.imgIcon.setImageResource(iconRes);

        Glide.with(holder.itemView.getContext())
                .load("http://pic.sdluzh.top/"+item.billIcon) // 假设 getClassifyIcon() 返回的是网络图片 URL
                .into(holder.imgIcon);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onItemClick(item);
        });
    }

    @Override
    public int getItemCount() {
        return dataList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgIcon;
        TextView txtName;

        ViewHolder(View itemView) {
            super(itemView);
            imgIcon = itemView.findViewById(R.id.imgIcon);
            txtName = itemView.findViewById(R.id.txtName);
        }
    }
}

