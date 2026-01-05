
package com.luzh.account.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;


import com.luzh.account.entity.BillEntity;

import java.util.List;

@Dao
public interface BillDao {

    @Insert
    void insert(BillEntity bill);

    @Query("SELECT * FROM bill ORDER BY bill_time DESC")
    List<BillEntity> getAll();
}
