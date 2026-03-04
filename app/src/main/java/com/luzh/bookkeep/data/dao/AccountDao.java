package com.luzh.bookkeep.data.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.luzh.bookkeep.entity.AccountEntity;
import java.util.List;

@Dao
public interface AccountDao {
    @Insert
    void insert(AccountEntity accounts);

    @Update
    void update(AccountEntity accounts);

    @Delete
    void delete(AccountEntity accounts);

    @Insert
    void insert(AccountEntity[] array);

    @Query("SELECT * FROM bill_account ORDER BY id ASC")
    List<AccountEntity> getAll();

    @Query("SELECT * FROM bill_account WHERE user_id = :userId ORDER BY id DESC")
    List<AccountEntity> getByUserId(String userId);

    @Query("SELECT * FROM bill_account WHERE account_type = :type")
    List<AccountEntity> getByType(String type);

    @Query("SELECT SUM(account_balance) FROM bill_account")
    double getTotalBalance();

    @Query("SELECT SUM(account_balance) FROM bill_account WHERE account_type = :type")
    double getBalanceByType(String type);

    @Query("DELETE FROM bill_account WHERE id = :id")
    void deleteById(int id);

    @Query("SELECT * FROM bill_account WHERE account_type = :type ORDER BY id ASC LIMIT 1")
    AccountEntity getFirstAccountByType(String type);

    @Query("SELECT * FROM bill_account WHERE id = :accountId")
    AccountEntity getById(Integer accountId);
}
