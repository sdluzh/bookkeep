
package com.luzh.bookkeep.data.db;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.luzh.bookkeep.data.dao.AccountDao;
import com.luzh.bookkeep.data.dao.AccountTransactionDao;
import com.luzh.bookkeep.data.dao.BillListDao;
import com.luzh.bookkeep.data.dao.BillBookDao;
import com.luzh.bookkeep.data.dao.BillClassTypeDao;
import com.luzh.bookkeep.data.dao.BudgetDao;
import com.luzh.bookkeep.data.dao.ReminderDao;
import com.luzh.bookkeep.data.dao.UserDao;
import com.luzh.bookkeep.entity.AccountEntity;
import com.luzh.bookkeep.entity.AccountTransactionEntity;
import com.luzh.bookkeep.entity.BillListEntity;
import com.luzh.bookkeep.entity.BillBook;
import com.luzh.bookkeep.entity.BillClassTypeEntity;
import com.luzh.bookkeep.entity.BudgetEntity;
import com.luzh.bookkeep.entity.ReminderEntity;
import com.luzh.bookkeep.entity.UserEntity;


@Database(entities = {
        BillListEntity.class,
        UserEntity.class,
        BillClassTypeEntity.class,
        BillBook.class,
        AccountEntity.class,
        AccountTransactionEntity.class,
        BudgetEntity.class,
        ReminderEntity.class
        },
        version = 1,
        exportSchema = false )
public abstract class AppDatabase extends RoomDatabase {
    public abstract BillListDao billListDao();
    public abstract UserDao userDao();
    public abstract BillBookDao billBookDao();
    public abstract BillClassTypeDao billClassTypeDao();
    public abstract AccountDao accountDao();
    public abstract AccountTransactionDao accountTransactionDao();
    public abstract BudgetDao budgetDao();
    public abstract ReminderDao reminderDao();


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
