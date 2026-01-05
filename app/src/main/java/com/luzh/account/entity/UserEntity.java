package com.luzh.account.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "user")
public class UserEntity {
    @PrimaryKey(autoGenerate = true)
    public int id;

    @ColumnInfo(name = "userId")
    public String userId;

    @ColumnInfo(name = "tel")
    public String tel;

    @ColumnInfo(name = "token")
    public String token;

    @ColumnInfo(name = "email")
    public String email;

    @ColumnInfo(name = "salt")
    public String salt;

    @ColumnInfo(name = "password")
    public String password;

    @ColumnInfo(name = "is_set_out")
    public String isSetOut;

    @ColumnInfo(name = "createtime")
    public String createTime;

    @ColumnInfo(name = "updatetime")
    public String updateTime;
}

