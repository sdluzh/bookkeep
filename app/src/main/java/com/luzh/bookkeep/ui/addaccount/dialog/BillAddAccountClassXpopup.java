package com.luzh.bookkeep.ui.addaccount.dialog;

import android.content.Context;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.luzh.bookkeep.R;
import com.luzh.bookkeep.javabean.ClassTypeBean;
import com.lxj.xpopup.core.CenterPopupView;

import java.util.List;

public class BillAddAccountClassXpopup  extends  CenterPopupView {

    private OnBillAddAccountListener listener;
    private List<ClassTypeBean> typeList;


    private TextView tvTitle;
    private RecyclerView recyclerView;
    private Button btnCancel;

    public BillAddAccountClassXpopup(@NonNull Context context, List<ClassTypeBean> typeList, OnBillAddAccountListener listener) {
        super(context);
        this.listener = listener;
        this.typeList = typeList;
    }


    @Override
    protected int getImplLayoutId() {
        return R.layout.xpopup_add_account_class;
    }


    @Override
    protected void onCreate() {
        super.onCreate();
        tvTitle = findViewById(R.id.tvTitle);
        recyclerView = findViewById(R.id.recyclerClassify);
        btnCancel = findViewById(R.id.btnCancel);

        btnCancel.setOnClickListener(v -> {
            dismiss();
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        BillClassTypeAdapter adapter = new BillClassTypeAdapter(typeList, classify -> {
            if (listener != null) {
                listener.onSuccess(classify);
            }
            dismiss();
        });
        recyclerView.setAdapter(adapter);

    }

}
