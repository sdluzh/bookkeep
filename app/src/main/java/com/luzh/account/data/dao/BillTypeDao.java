package com.luzh.account.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.luzh.account.entity.BillTypeEntity;

import java.util.List;

@Dao
public interface BillTypeDao {
    @Insert
    void insert(BillTypeEntity billType);

    @Query("SELECT * FROM bill_type")
    List<BillTypeEntity> getAllBillTypes();

    @Query("SELECT COUNT(*) FROM bill_type WHERE id = :id")
    int countBillTypeById(int id);

    @Insert
    void insert(BillTypeEntity[] array);
}
