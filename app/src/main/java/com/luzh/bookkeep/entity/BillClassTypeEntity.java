package com.luzh.bookkeep.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity(tableName = "bill_class_type")
public class BillClassTypeEntity implements Serializable {

    public static final int TYPE_EXPENSE = 1;
    public static final int TYPE_INCOME = 2;

    @PrimaryKey(autoGenerate = true)
    public Integer id;//分类id

    @ColumnInfo(name = "bill_class_id")
    public Integer billClassId;//http账单分类id

    @ColumnInfo(name = "bill_name")
    public String billName;//名称

    @ColumnInfo(name = "bill_icon")
    public String billIcon;//图标

    @ColumnInfo(name = "bill_class_name")
    public String billClassName;//分类名称
    @ColumnInfo(name = "bill_class_icon")
    public String billClassIcon;//分类图标
    @ColumnInfo(name = "bill_class_type")
    public String billClassType;//分类类型//1支出 2收入

    @ColumnInfo(name = "soft")
    public Integer soft;//排序


    @ColumnInfo(name = "user_id")
    public String userId;//用户id

    @ColumnInfo(name = "app_id")
    public String appId;//appid


    @ColumnInfo(name = "is_update")
    public String isUptade;//是否更新

    @ColumnInfo(name = "createtime")
    public String createTime;//创建时间

    @ColumnInfo(name = "updatetime")
    public String updateTime;


    public BillClassTypeEntity() {
    }

    @Ignore
    public BillClassTypeEntity(int id, int billClassId, String billName, String billIcon, String billClassName, String billClassIcon, String billClassType, int soft, String userId, String appId, String isUptade, String createTime, String updateTime) {
        this.id = id;
        this.billClassId = billClassId;
        this.billName = billName;
        this.billIcon = billIcon;
        this.billClassName = billClassName;
        this.billClassIcon = billClassIcon;
        this.billClassType = billClassType;
        this.soft = soft;
        this.userId = userId;
        this.appId = appId;
        this.isUptade = isUptade;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }

    @Ignore
    public BillClassTypeEntity(int billClassId, String billName, String billIcon, String billClassName, String billClassIcon, String billClassType, int soft, String userId, String appId, String isUptade, String createTime, String updateTime) {
        this.billClassId = billClassId;
        this.billName = billName;
        this.billIcon = billIcon;
        this.billClassName = billClassName;
        this.billClassIcon = billClassIcon;
        this.billClassType = billClassType;
        this.soft = soft;
        this.userId = userId;
        this.appId = appId;
        this.isUptade = isUptade;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }

    @Override
    public String toString() {
        return "BillClassTypeEntity{" +
                "id=" + id +
                ", billClassId=" + billClassId +
                ", billName='" + billName + '\'' +
                ", billIcon='" + billIcon + '\'' +
                ", billClassName='" + billClassName + '\'' +
                ", billClassIcon='" + billClassIcon + '\'' +
                ", billClassType='" + billClassType + '\'' +
                ", soft=" + soft +
                ", userId='" + userId + '\'' +
                ", appId='" + appId + '\'' +
                ", isUptade='" + isUptade + '\'' +
                ", createTime='" + createTime + '\'' +
                ", updateTime='" + updateTime + '\'' +
                '}';
    }
}

