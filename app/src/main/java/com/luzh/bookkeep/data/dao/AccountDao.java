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


    @Query("SELECT * FROM bill_account WHERE account_type = :type")
    List<AccountEntity> getByType(String type);

    @Query("DELETE FROM bill_account WHERE id = :id")
    void deleteById(int id);


    @Query("SELECT * FROM bill_account WHERE id = :accountId")
    AccountEntity getById(Integer accountId);

    @Query("SELECT * FROM bill_account WHERE is_delete = '0' ORDER BY update_time DESC")
    List<AccountEntity> getAllAccounts();


    @Query("SELECT * FROM bill_account WHERE user_id = :userId AND is_delete = '0' ORDER BY update_time DESC")
    List<AccountEntity> getByUserId(String userId);

    @Query("SELECT * FROM bill_account WHERE user_id = :userId AND is_default = '1' LIMIT 1")
    AccountEntity getDefaultAccount(String userId);

    @Query("SELECT * FROM bill_account WHERE account_type = :type LIMIT 1")
    AccountEntity getFirstAccountByType(String type);

    @Query("UPDATE bill_account SET account_balance = :balance WHERE id = :id")
    void updateBalance(int id, double balance);

    @Query("SELECT SUM(account_balance) FROM bill_account WHERE is_delete = '0'")
    double getTotalBalance();

    @Query("SELECT SUM(account_balance) FROM bill_account WHERE account_type = :type AND is_delete = '0'")
    double getBalanceByType(String type);

}
