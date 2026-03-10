package com.luzh.bookkeep.data.dao;


import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.luzh.bookkeep.entity.BudgetEntity;

@Dao
public interface BudgetDao {

    @Insert
    long insert(BudgetEntity budget);

    @Update
    void update(BudgetEntity budget);

    @Query("SELECT * FROM budget WHERE user_id = :userId AND month = :month LIMIT 1")
    BudgetEntity getBudgetByMonth(String userId, String month);

    @Query("DELETE FROM budget WHERE id = :id")
    void deleteById(int id);
}

