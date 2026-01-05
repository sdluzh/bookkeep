package com.luzh.account.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "bill_type")
public class BillTypeEntity {
    @PrimaryKey(autoGenerate = true)
    public int id;

    @ColumnInfo(name = "name")
    public String name;

    @ColumnInfo(name = "is_http")
    public String isHttp;

    @ColumnInfo(name = "createtime")
    public String createTime;

    @ColumnInfo(name = "updatetime")
    public String updateTime;

    public BillTypeEntity(int id, String name, String isHttp, String createTime, String updateTime) {
        this.id = id;
        this.name = name;
        this.isHttp = isHttp;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }
}

