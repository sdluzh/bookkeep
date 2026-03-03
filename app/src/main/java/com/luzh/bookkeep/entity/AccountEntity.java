package com.luzh.bookkeep.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity(tableName = "bill_account")
public class AccountEntity  implements Serializable {
    @PrimaryKey(autoGenerate = true)
    public int id;

    @ColumnInfo(name = "account_name")
    public String accountName; // 账户名称

    @ColumnInfo(name = "account_type")
    public String accountType; // 账户类型（现金、银行卡、支付宝、微信、理财、其他）

    @ColumnInfo(name = "account_balance")
    public double accountBalance; // 账户余额

    @ColumnInfo(name = "account_icon")
    public String accountIcon; // 账户图标

    @ColumnInfo(name = "account_remark")
    public String accountRemark; // 备注

    @ColumnInfo(name = "user_id")
    public String userId; // 用户 ID

    @ColumnInfo(name = "is_default")
    public String isDefault; // 是否默认账户（0-否，1-是）

    @ColumnInfo(name = "is_delete")
    public String isDelete;// 是否删除（0-否，1-是）

    @ColumnInfo(name = "is_http")
    public String isHttp;// 是否同步（0-否，1-是）


    @ColumnInfo(name = "create_time")
    public String createTime; // 创建时间

    @ColumnInfo(name = "update_time")
    public String updateTime; // 更新时间

    @Ignore
    public AccountEntity(int id, String accountName, String accountType, double accountBalance, String accountIcon, String accountRemark, String userId, String isDefault, String createTime, String updateTime) {
        this.id = id;
        this.accountName = accountName;
        this.accountType = accountType;
        this.accountBalance = accountBalance;
        this.accountIcon = accountIcon;
        this.accountRemark = accountRemark;
        this.userId = userId;
        this.isDefault = isDefault;
        this.createTime = createTime;
        this.updateTime = updateTime;
        this.isDelete = "0";
        this.isHttp = "0";
    }
    public AccountEntity() {
    }
    @Ignore
    public AccountEntity(String accountName, String accountType, double accountBalance, String accountIcon, String accountRemark, String userId, String isDefault, String createTime, String updateTime) {
        this.accountName = accountName;
        this.accountType = accountType;
        this.accountBalance = accountBalance;
        this.accountIcon = accountIcon;
        this.accountRemark = accountRemark;
        this.userId = userId;
        this.isDefault = isDefault;
        this.createTime = createTime;
        this.updateTime = updateTime;
        this.isDelete = "0";
        this.isHttp = "0";
    }
}
