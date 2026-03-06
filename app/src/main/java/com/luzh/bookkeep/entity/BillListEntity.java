
package com.luzh.bookkeep.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.io.Serializable;


@Entity(tableName = "bill_list")
public class BillListEntity implements Serializable {
    @PrimaryKey(autoGenerate = true)
    public Integer id;

    @ColumnInfo(name = "bill_time")
    public String billTime;

    @ColumnInfo(name = "bill_list_id")
    public int billListId;//http账单id

    @ColumnInfo(name = "bill_type_id")
    public int billTypeId; //类型

    @ColumnInfo(name = "bill_money")
    public double billMoney;//金额

    @ColumnInfo(name = "bill_book_id")
    public Integer billBookId;//账单账本id

    @ColumnInfo(name = "bill_account_id")
    public Integer accountId; // 账户 ID

    @ColumnInfo(name = "bill_photo")
    public String billPhoto;// 图片

    @ColumnInfo(name = "bill_photo_local")
    public String billPhotoLocal;// 本地图片

    @ColumnInfo(name = "remark")
    public String remark;//备注

    @ColumnInfo(name = "is_del")
    public String isDel;

    @ColumnInfo(name = "is_update")
    public String isUpdate;//


    @ColumnInfo(name = "user_id")
    public String userId;//用户id

    @ColumnInfo(name = "app_id")
    public String appId;//appid

    @ColumnInfo(name = "createtime")
    public String createTime;

    @ColumnInfo(name = "updatetime")
    public String updateTime;


    public BillListEntity() {
    }

    @Ignore
    public BillListEntity(Integer id, String billTime, int billListId, int billTypeId, double billMoney, Integer billBookId, String billPhoto, String billPhotoLocal, String remark, String isDel, String isUpdate, String userId, String appId, String createTime, String updateTime) {
        this.id = id;
        this.billTime = billTime;
        this.billListId = billListId;
        this.billTypeId = billTypeId;
        this.billMoney = billMoney;
        this.billBookId = billBookId;
        this.billPhoto = billPhoto;
        this.billPhotoLocal = billPhotoLocal;
        this.remark = remark;
        this.isDel = isDel;
        this.isUpdate = isUpdate;
        this.userId = userId;
        this.appId = appId;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }

    @Ignore
    public BillListEntity(String billTime, int billListId, int billTypeId, double billMoney, Integer billBookId, String billPhoto, String billPhotoLocal, String remark, String isDel, String isUpdate, String userId, String appId, String createTime, String updateTime) {
        this.billTime = billTime;
        this.billListId = billListId;
        this.billTypeId = billTypeId;
        this.billMoney = billMoney;
        this.billBookId = billBookId;
        this.billPhoto = billPhoto;
        this.billPhotoLocal = billPhotoLocal;
        this.remark = remark;
        this.isDel = isDel;
        this.isUpdate = isUpdate;
        this.userId = userId;
        this.appId = appId;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }

    @Ignore
    public BillListEntity(String billTime, int billListId, int billTypeId, double billMoney, Integer billBookId,Integer accountId, String billPhoto, String billPhotoLocal, String remark, String isDel, String isUpdate, String userId, String appId, String createTime, String updateTime) {
        this.billTime = billTime;
        this.billListId = billListId;
        this.billTypeId = billTypeId;
        this.billMoney = billMoney;
        this.billBookId = billBookId;
        this.accountId = accountId;
        this.billPhoto = billPhoto;
        this.billPhotoLocal = billPhotoLocal;
        this.remark = remark;
        this.isDel = isDel;
        this.isUpdate = isUpdate;
        this.userId = userId;
        this.appId = appId;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }

    @Override
    public String toString() {
        return "BillListEntity{" +
                "id=" + id +
                ", billTime='" + billTime + '\'' +
                ", billListId=" + billListId +
                ", billTypeId=" + billTypeId +
                ", billMoney=" + billMoney +
                ", billBookId=" + billBookId +
                ", accountId=" + accountId +
                ", billPhoto='" + billPhoto + '\'' +
                ", billPhotoLocal='" + billPhotoLocal + '\'' +
                ", remark='" + remark + '\'' +
                ", isDel='" + isDel + '\'' +
                ", isUpdate='" + isUpdate + '\'' +
                ", userId='" + userId + '\'' +
                ", appId='" + appId + '\'' +
                ", createTime='" + createTime + '\'' +
                ", updateTime='" + updateTime + '\'' +
                '}';
    }
}
