package com.luzh.bookkeep.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "budget")
public class BudgetEntity {

    @PrimaryKey(autoGenerate = true)
    public Integer id;

    @ColumnInfo(name = "user_id")
    public String userId;

    @ColumnInfo(name = "month")
    public String month;

    @ColumnInfo(name = "amount")
    public double amount;

    @ColumnInfo(name = "create_time")
    public String createTime;

    @ColumnInfo(name = "update_time")
    public String updateTime;

    public BudgetEntity() {
    }

    @Ignore
    public BudgetEntity(String userId, String month, double amount, String createTime, String updateTime) {
        this.userId = userId;
        this.month = month;
        this.amount = amount;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }

    @Override
    public String toString() {
        return "BudgetEntity{" +
                "id=" + id +
                ", userId='" + userId + '\'' +
                ", month='" + month + '\'' +
                ", amount=" + amount +
                ", createTime='" + createTime + '\'' +
                ", updateTime='" + updateTime + '\'' +
                '}';
    }
}
