package com.luzh.account.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.luzh.account.entity.ClassTypeEntity;

import java.util.List;

@Dao
public interface ClassTypeDao {
    @Insert
    void insert(ClassTypeEntity classType);

    @Query("SELECT * FROM class_type")
    List<ClassTypeEntity> getAllClassTypes();

    @Query("SELECT COUNT(*) FROM class_type WHERE id = :id")
    int countClassTypeById(int id);

    @Insert
    void insert(ClassTypeEntity[] array);
}

