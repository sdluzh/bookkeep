package com.luzh.bookkeep.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "account_transaction")
public class AccountTransactionEntity {
    @PrimaryKey(autoGenerate = true)
    public Integer id;

    @ColumnInfo(name = "account_id")
    public Integer accountId; // 账户 ID

    @ColumnInfo(name = "transaction_type")
    public String transactionType; // 交易类型（income-收入，expense-支出）

    @ColumnInfo(name = "amount")
    public double amount; // 变动金额

    @ColumnInfo(name = "balance_before")
    public double balanceBefore; // 变动前余额

    @ColumnInfo(name = "balance_after")
    public double balanceAfter; // 变动后余额

    @ColumnInfo(name = "bill_id")
    public Integer billId; // 关联的账单 ID

    @ColumnInfo(name = "remark")
    public String remark; // 备注

    @ColumnInfo(name = "user_id")
    public String userId; // 用户 ID

    @ColumnInfo(name = "create_time")
    public String createTime; // 创建时间

    public AccountTransactionEntity() {
    }

    @Ignore
    public AccountTransactionEntity(Integer accountId, String transactionType, double amount,
                                   double balanceBefore, double balanceAfter, Integer billId,
                                   String remark, String userId, String createTime) {
        this.accountId = accountId;
        this.transactionType = transactionType;
        this.amount = amount;
        this.balanceBefore = balanceBefore;
        this.balanceAfter = balanceAfter;
        this.billId = billId;
        this.remark = remark;
        this.userId = userId;
        this.createTime = createTime;
    }
}
