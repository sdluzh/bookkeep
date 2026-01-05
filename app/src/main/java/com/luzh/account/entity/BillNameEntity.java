package com.luzh.account.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "billname")
public class BillNameEntity {
    @PrimaryKey
    public int id;

    @ColumnInfo(name = "b_name")
    public String bName;

    @ColumnInfo(name = "billbook_id")
    public int billbookId;

    @ColumnInfo(name = "is_default")
    public int isDefault;

    @ColumnInfo(name = "is_http")
    public String isHttp;

    @ColumnInfo(name = "createtime")
    public String createTime;

    @ColumnInfo(name = "updatetime")
    public String updateTime;
}
