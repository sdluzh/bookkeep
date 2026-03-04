package com.luzh.bookkeep.ui.addbill.dialog;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.luzh.bookkeep.R;
import com.luzh.bookkeep.entity.AccountEntity;
import com.lxj.xpopup.core.CenterPopupView;

import java.util.List;

public class BillAddSelectXpopup extends CenterPopupView {

    private OnBillAddAccountListener listener;
    private List<AccountEntity> accountList;

    private TextView tvTitle;
    private RecyclerView recyclerView;
    private Button btnCancel;

    public BillAddSelectXpopup(@NonNull Context context, List<AccountEntity> accountList, OnBillAddAccountListener listener) {
        super(context);
        this.listener = listener;
        this.accountList = accountList;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.xpopup_add_account_select;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        tvTitle = findViewById(R.id.tvTitle);
        recyclerView = findViewById(R.id.recyclerAccount);
        btnCancel = findViewById(R.id.btnCancel);

        btnCancel.setOnClickListener(v -> {
            dismiss();
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        BillAddSelectAdapter adapter = new BillAddSelectAdapter(accountList, account -> {
            if (listener != null) {
                listener.onSuccess(account);
            }
            dismiss();
        });
        recyclerView.setAdapter(adapter);
    }
}
