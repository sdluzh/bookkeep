
package com.luzh.account.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "bill")
public class BillEntity {
    @PrimaryKey(autoGenerate = true)
    public long id;
    public String title;
    public double amount;
    public String type; // income / expense
    public long time;

    public BillEntity(String title, double amount, String type, long time) {
        this.title = title;
        this.amount = amount;
        this.type = type;
        this.time = time;
    }
}
