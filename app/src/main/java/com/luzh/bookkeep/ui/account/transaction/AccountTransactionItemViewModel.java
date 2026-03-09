package com.luzh.bookkeep.ui.account.transaction;


import android.text.TextUtils;
import android.util.Log;

import androidx.databinding.ObservableField;

import com.luzh.bookkeep.entity.AccountEntity;
import com.luzh.bookkeep.entity.AccountTransactionEntity;
import com.luzh.bookkeep.entity.BillClassTypeEntity;
import com.luzh.bookkeep.entity.BillListEntity;

import java.text.DecimalFormat;

import me.luzh.mvvmhabit.base.ItemViewModel;
import me.luzh.mvvmhabit.utils.StringUtils;

public class AccountTransactionItemViewModel extends ItemViewModel<TransactionViewModel> {
    public ObservableField<String> transactionType = new ObservableField<>("");
    public ObservableField<String> amount = new ObservableField<>("");
    public ObservableField<String> balanceBefore = new ObservableField<>("");
    public ObservableField<String> balanceAfter = new ObservableField<>("");
    public ObservableField<String> remark = new ObservableField<>("");
    public ObservableField<String> createTime = new ObservableField<>("");
    public ObservableField<String> accountName = new ObservableField<>("");
    public ObservableField<String> billInfo = new ObservableField<>("");
    public ObservableField<Boolean> hasBillInfo = new ObservableField<>(false);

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
        
        // 加载账户信息
        loadAccountName();
        
        // 加载关联的账单信息
        loadBillInfo();
    }
    
    /**
     * 加载账户名称
     */
    private void loadAccountName() {
        if (transaction.accountId != null && transaction.accountId > 0) {
            try {
                AccountEntity account = viewModel.getBillRepository().getAccountById(transaction.accountId);
                if (account != null) {
                    accountName.set(account.accountName);
                } else {
                    accountName.set("未知账户");
                }
            } catch (Exception e) {
                e.printStackTrace();
                accountName.set("未知账户");
            }
        } else {
            accountName.set("");
        }
    }
    
    /**
     * 加载关联的账单信息
     */
    private void loadBillInfo() {
        Log.d("loadBillInfo", "账单id：" + transaction.billId);
        if (transaction.billId != null && transaction.billId > 0) {
            try {
                BillListEntity bill = viewModel.getBillRepository().getBillById(transaction.billId);
                Log.d("loadBillInfo", bill.toString());
                if (bill != null) {
                    // 获取分类信息
                    BillClassTypeEntity billClassTypeEntity = viewModel.getBillRepository().getBillClassTypeById(bill.billTypeId);
                    Log.e("loadBillInfo", billClassTypeEntity.toString());
                    String billName = billClassTypeEntity.billName;
                    String billClassName = billClassTypeEntity.billClassName;

                    String billNameStr = !StringUtils.isEmpty(billName) ? billName : "未知";
                    String billClassNameStr = !StringUtils.isEmpty(billClassName) ? billClassName : "未知";

                    // 构建账单信息显示
                    String info = billClassNameStr +"-" +billNameStr + " • ¥" + decimalFormat.format(bill.billMoney);
                    billInfo.set(info);
                    hasBillInfo.set(true);
                } else {
                    billInfo.set("");
                    hasBillInfo.set(false);
                }
            } catch (Exception e) {
                e.printStackTrace();
                billInfo.set("");
                hasBillInfo.set(false);
            }
        } else {
            billInfo.set("");
            hasBillInfo.set(false);
        }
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

