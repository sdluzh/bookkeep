
package com.luzh.account.data.db;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.luzh.account.data.dao.BillClassDao;
import com.luzh.account.data.dao.BillDao;
import com.luzh.account.data.dao.BillTypeDao;
import com.luzh.account.data.dao.ClassTypeDao;
import com.luzh.account.data.dao.UserDao;
import com.luzh.account.entity.BillClassEntity;
import com.luzh.account.entity.BillEntity;
import com.luzh.account.entity.BillNameEntity;
import com.luzh.account.entity.BillTypeEntity;
import com.luzh.account.entity.ClassTypeEntity;
import com.luzh.account.entity.UserEntity;


@Database(entities = {
        BillEntity.class,
        UserEntity.class,
        BillClassEntity.class,
        BillTypeEntity.class,
        ClassTypeEntity.class,
        BillNameEntity.class
        },
        version = 1,
        exportSchema = false )
public abstract class AppDatabase extends RoomDatabase {
    public abstract BillDao billDao();
    public abstract UserDao userDao();
    public abstract BillClassDao billClassDao();
    public abstract BillTypeDao billTypeDao();
    public abstract ClassTypeDao classTypeDao();


    private static AppDatabase INSTANCE;


    public static synchronized AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(//构建数据库
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "family_ledger.db"
                    )
                    .allowMainThreadQueries()//允许主线程查询（仅用于调试
                    .build();
                new DatabaseInitializer().initDatabase(INSTANCE);
        }
        return INSTANCE;
    }
}
