package com.luzh.bookkeep.ui.addaccount.dialog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.luzh.bookkeep.R;
import com.luzh.bookkeep.entity.BillClassTypeEntity;
import com.luzh.bookkeep.javabean.ClassTypeBean;

import java.util.List;

public class BillClassTypeAdapter extends RecyclerView.Adapter<BillClassTypeAdapter.ViewHolder> {
    private List<ClassTypeBean> dataList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(BillClassTypeEntity classify);
    }

    public BillClassTypeAdapter(List<ClassTypeBean> dataList, OnItemClickListener listener) {
        this.dataList = dataList;
        this.listener = listener;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_bill_class_type, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        ClassTypeBean type = dataList.get(position);
        holder.txtTitle.setText(type.getClassTypeName());

        BillClassifyAdapter childAdapter = new BillClassifyAdapter(type.getBillClassTypeEntity(), listener);
        holder.recyclerChild.setLayoutManager(new GridLayoutManager(holder.itemView.getContext(), 4));
        holder.recyclerChild.setAdapter(childAdapter);
    }

    @Override
    public int getItemCount() {
        return dataList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtTitle;
        RecyclerView recyclerChild;

        ViewHolder(View itemView) {
            super(itemView);
            txtTitle = itemView.findViewById(R.id.txtTitle);
            recyclerChild = itemView.findViewById(R.id.recyclerChild);
        }
    }
}

