package com.luzh.bookkeep.ui.addbill.dialog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.luzh.bookkeep.R;
import com.luzh.bookkeep.entity.AccountEntity;

import java.util.List;

public class BillAddSelectAdapter extends RecyclerView.Adapter<BillAddSelectAdapter.ViewHolder> {
    private List<AccountEntity> dataList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(AccountEntity account);
    }

    public BillAddSelectAdapter(List<AccountEntity> dataList, OnItemClickListener listener) {
        this.dataList = dataList;
        this.listener = listener;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_add_select_bill, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        AccountEntity item = dataList.get(position);
        holder.txtAccountName.setText(item.accountName != null ? item.accountName : "未知账户");
        holder.txtAccountType.setText(item.accountType != null ? item.accountType : "其他");
        holder.txtBalance.setText(String.format("¥%.2f", item.accountBalance));
        Glide.with(holder.itemView.getContext())
                .load("http://pics.jjsos.cn/"+item.accountIcon) // 假设 getClassifyIcon() 返回的是网络图片 URL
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
        TextView txtAccountName;
        TextView txtAccountType;
        TextView txtBalance;

        ViewHolder(View itemView) {
            super(itemView);
            imgIcon = itemView.findViewById(R.id.imgIcon);
            txtAccountName = itemView.findViewById(R.id.txtAccountName);
            txtAccountType = itemView.findViewById(R.id.txtAccountType);
            txtBalance = itemView.findViewById(R.id.txtBalance);
        }
    }
}
