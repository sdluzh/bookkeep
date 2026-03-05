package com.luzh.bookkeep.data.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.luzh.bookkeep.entity.AccountTransactionEntity;

import java.util.List;

@Dao
public interface AccountTransactionDao {
    @Insert
    void insert(AccountTransactionEntity transaction);

    @Query("SELECT * FROM account_transaction WHERE account_id = :accountId ORDER BY create_time DESC")
    List<AccountTransactionEntity> getByAccountId(int accountId);

    @Query("SELECT * FROM account_transaction WHERE bill_id = :billId")
    AccountTransactionEntity getByBillId(int billId);

    @Query("DELETE FROM account_transaction WHERE id = :id")
    void deleteById(int id);

    @Query("SELECT * FROM account_transaction ORDER BY create_time DESC")
    List<AccountTransactionEntity> getAll();
}

