package com.luzh.bookkeep.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "bill_book_name")
public class BillBook {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    public Integer id;

    @ColumnInfo(name = "bill_book_id")
    public Integer billBookId;//http账单账本id

    @ColumnInfo(name = "bill_book_name")
    public String billBookName;//账本名称

    @ColumnInfo(name = "bill_book_icon")
    public String billBookIcon;//账本图标

    @ColumnInfo(name = "is_default")
    public int isDefault;//1默认账本 0非默认账本

    @ColumnInfo(name = "is_update")
    public String isUpdate;

    @ColumnInfo(name = "user_id")
    public String userId;//用户id

    @ColumnInfo(name = "app_id")
    public String appId;//appid

    @ColumnInfo(name = "createtime")
    public String createTime;

    @ColumnInfo(name = "updatetime")
    public String updateTime;


    public BillBook() {
    }

    @Ignore
    public BillBook(Integer id, Integer billBookId, String billBookName, String billBookIcon, int isDefault, String isUpdate, String userId, String appId, String createTime, String updateTime) {
        this.id = id;
        this.billBookId = billBookId;
        this.billBookName = billBookName;
        this.billBookIcon = billBookIcon;
        this.isDefault = isDefault;
        this.isUpdate = isUpdate;
        this.userId = userId;
        this.appId = appId;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }
    @Ignore
    public BillBook(Integer billBookId, String billBookName, String billBookIcon, int isDefault, String isUpdate, String userId, String appId, String createTime, String updateTime) {
        this.billBookId = billBookId;
        this.billBookName = billBookName;
        this.billBookIcon = billBookIcon;
        this.isDefault = isDefault;
        this.isUpdate = isUpdate;
        this.userId = userId;
        this.appId = appId;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }
}
