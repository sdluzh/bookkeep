
package com.luzh.account.data;

import android.content.Context;


import com.luzh.account.data.db.AppDatabase;
import com.luzh.account.entity.BillEntity;

import java.util.List;

public class BillRepository {

    private final AppDatabase db;

    public BillRepository(Context context) {
        db = AppDatabase.getInstance(context);
    }

    public void addBill(BillEntity bill) {
        db.billDao().insert(bill);
    }

    public List<BillEntity> getBills() {
        return db.billDao().getAll();
    }
}
