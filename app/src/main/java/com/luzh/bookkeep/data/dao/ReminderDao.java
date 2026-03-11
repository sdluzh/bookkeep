package com.luzh.bookkeep.data.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.luzh.bookkeep.entity.ReminderEntity;

import java.util.List;

@Dao
public interface ReminderDao {

    @Insert
    long insert(ReminderEntity reminder);

    @Update
    void update(ReminderEntity reminder);

    @Delete
    void delete(ReminderEntity reminder);

    @Query("SELECT * FROM reminder WHERE user_id = :userId ORDER BY create_time DESC")
    List<ReminderEntity> getAllByUserId(String userId);

    @Query("UPDATE reminder SET enabled = :enabled WHERE id = :id")
    void updateEnabled(int id, boolean enabled);
}

