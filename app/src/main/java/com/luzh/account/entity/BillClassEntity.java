package com.luzh.account.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "billclass")
public class BillClassEntity {
    @PrimaryKey(autoGenerate = true)
    public int id;

    @ColumnInfo(name = "name")
    public String name;

    @ColumnInfo(name = "icon")
    public String icon;

    @ColumnInfo(name = "bill_type_id")
    public int billTypeId;

    @ColumnInfo(name = "class_type_id")
    public int classTypeId;

    @ColumnInfo(name = "soft")
    public int soft;

    @ColumnInfo(name = "createtime")
    public String createTime;

    @ColumnInfo(name = "updatetime")
    public String updateTime;

    public BillClassEntity(int id, String name, String icon, int billTypeId, int classTypeId, int soft, String createTime, String updateTime) {
        this.id = id;
        this.name = name;
        this.icon = icon;
        this.billTypeId = billTypeId;
        this.classTypeId = classTypeId;
        this.soft = soft;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }
}

