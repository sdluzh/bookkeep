
package com.luzh.bookkeep.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;


import com.luzh.bookkeep.entity.BillListEntity;

import java.util.List;

@Dao
public interface BillListDao {

    @Insert
    void insert(BillListEntity bill);

    @Query("SELECT * FROM bill_list ORDER BY bill_time DESC")
    List<BillListEntity> getAll();

    @Query("DELETE FROM bill_list WHERE id = :id")
    void delete(Integer id);
}
