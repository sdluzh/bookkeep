package com.luzh.account.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.luzh.account.entity.BillClassEntity;

import java.util.List;

@Dao
public interface BillClassDao {
    @Insert
    void insert(BillClassEntity billClass);

    @Query("SELECT * FROM billclass")
    List<BillClassEntity> getAllBillClasses();

    @Query("SELECT COUNT(*) FROM billclass WHERE id = :id")
    int countBillClassById(int id);

    @Insert
    void insert(BillClassEntity[] array);
}

