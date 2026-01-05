package com.luzh.account.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.luzh.account.entity.UserEntity;

import java.util.List;

@Dao
public interface UserDao {
    @Insert
    void insert(UserEntity user);

    @Query("SELECT * FROM user")
    List<UserEntity> getAllUsers();

    @Query("SELECT COUNT(*) FROM user WHERE id = :id")
    int countUserById(int id);
}

