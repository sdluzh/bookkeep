
package com.luzh.account.data.db;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.luzh.account.data.dao.BillDao;
import com.luzh.account.entity.BillEntity;


@Database(entities = {BillEntity.class}, version = 1,exportSchema = false )
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase INSTANCE;

    public abstract BillDao billDao();

    public static synchronized AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(
                    context.getApplicationContext(),
                    AppDatabase.class,
                    "family_ledger.db"
            ).allowMainThreadQueries().build();
        }
        return INSTANCE;
    }
}
