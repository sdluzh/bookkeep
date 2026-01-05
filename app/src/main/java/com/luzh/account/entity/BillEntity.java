
package com.luzh.account.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "bill")
public class BillEntity {
    @PrimaryKey(autoGenerate = true)
    public int id;

    @ColumnInfo(name = "type_id")
    public int typeId; // 支出1收入2转账3

    @ColumnInfo(name = "money")
    public String money;

    @ColumnInfo(name = "classify_id")
    public int classifyId;

    @ColumnInfo(name = "account_id")
    public int accountId;

    @ColumnInfo(name = "bill_photo")
    public String billPhoto;

    @ColumnInfo(name = "bill_photo_local")
    public String billPhotoLocal;

    @ColumnInfo(name = "remark")
    public String remark;

    @ColumnInfo(name = "billbook_id_local")
    public int billbookIdLocal;

    @ColumnInfo(name = "billbook_id")
    public int billbookId;

    @ColumnInfo(name = "is_http")
    public String isHttp;

    @ColumnInfo(name = "bill_http_id")
    public String billHttpId;

    @ColumnInfo(name = "is_del")
    public String isDel;

    @ColumnInfo(name = "bill_time")
    public String billTime;

    @ColumnInfo(name = "createtime")
    public String createTime;

    @ColumnInfo(name = "updatetime")
    public String updateTime;
}
