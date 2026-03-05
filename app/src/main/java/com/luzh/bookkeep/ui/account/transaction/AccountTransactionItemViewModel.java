package com.luzh.bookkeep.ui.account.transaction;


import android.text.TextUtils;

import androidx.databinding.ObservableField;

import com.luzh.bookkeep.entity.AccountTransactionEntity;

import java.text.DecimalFormat;

import me.luzh.mvvmhabit.base.ItemViewModel;

public class AccountTransactionItemViewModel extends ItemViewModel<TransactionViewModel> {
    public ObservableField<String> transactionType = new ObservableField<>("");
    public ObservableField<String> amount = new ObservableField<>("");
    public ObservableField<String> balanceBefore = new ObservableField<>("");
    public ObservableField<String> balanceAfter = new ObservableField<>("");
    public ObservableField<String> remark = new ObservableField<>("");
    public ObservableField<String> createTime = new ObservableField<>("");

    private AccountTransactionEntity transaction;
    private DecimalFormat decimalFormat = new DecimalFormat("0.00");

    public AccountTransactionItemViewModel(TransactionViewModel viewModel, AccountTransactionEntity transaction) {
        super(viewModel);
        this.transaction = transaction;

        // 设置交易类型显示
        String typeText = getTransactionTypeText(transaction.transactionType);
        transactionType.set(typeText);

        // 设置金额（带符号）
        double amt = transaction.amount;
        if ("adjustment_out".equals(transaction.transactionType) ||
            "clear_out".equals(transaction.transactionType) ||
            "expense".equals(transaction.transactionType)) {
            amount.set("-¥" + decimalFormat.format(amt));
        } else {
            amount.set("+¥" + decimalFormat.format(amt));
        }

        balanceBefore.set("¥" + decimalFormat.format(transaction.balanceBefore));
        balanceAfter.set("¥" + decimalFormat.format(transaction.balanceAfter));
        remark.set(TextUtils.isEmpty(transaction.remark) ? "-" : transaction.remark);
        createTime.set(transaction.createTime);
    }

    private String getTransactionTypeText(String type) {
        switch (type) {
            case "initial":
                return "初始入账";
            case "income":
                return "收入";
            case "expense":
                return "支出";
            case "adjustment_in":
                return "余额调增";
            case "adjustment_out":
                return "余额调减";
            case "clear_in":
                return "清入";
            case "clear_out":
                return "清出";
            default:
                return type;
        }
    }

    public AccountTransactionEntity getTransaction() {
        return transaction;
    }
}

