package com.luzh.bookkeep.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.luzh.bookkeep.entity.UserEntity;

import java.util.List;

@Dao
public interface UserDao {
    @Insert
    void insert(UserEntity user);

    @Query("SELECT * FROM user")
    List<UserEntity> getAllUsers();

    @Query("SELECT COUNT(*) FROM user WHERE id = :id")
    int countUserById(int id);

    @Query("SELECT * FROM user WHERE username = :userName AND password = :userPwd")
    UserEntity getUserByName(String userName,String userPwd);

    @Query("UPDATE user SET username = :userName, password = :userPwd, user_id = :userId, token = :token, is_set_out = :isSetOutStr, update_time = :updateTime WHERE id = :id")
    void UpdateUserById(Integer id, String userName, String userPwd,String userId,String token,String isSetOutStr,String updateTime);

    @Query("UPDATE user SET is_set_out = 1")
    void setUserIsSetOut();

    @Query("SELECT * FROM user WHERE is_set_out = 0")
    UserEntity getUserOnLine();

    @Query("SELECT * FROM user WHERE token = :token")
    UserEntity getUserByToken(String token);
}

