
package com.luzh.bookkeep.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;


import com.luzh.bookkeep.entity.BillListEntity;

import java.util.List;

@Dao
public interface BillListDao {

    @Insert
    long insert(BillListEntity bill);

    @Query("SELECT * FROM bill_list ORDER BY bill_time DESC")
    List<BillListEntity> getAll();

    @Query("DELETE FROM bill_list WHERE id = :id")
    void delete(Integer id);


    @Query("UPDATE bill_list SET bill_type_id = :billTypeId, bill_list_id = :billListId, bill_time = :billTime, bill_book_id = :billBookId, bill_account_id = :accountId, bill_photo = :billPhoto, bill_photo_local = :billPhotoLocal, user_id = :userId, app_id = :appId, createtime = :createTime, updatetime = :updateTime, is_del = :isDel, is_update = :isUpdate, bill_money = :billMoney, remark = :remark WHERE id = :id")
    void update(int billTypeId, int billListId, String billTime, Integer billBookId, Integer id, Integer accountId, String billPhoto, String billPhotoLocal, String userId, String appId, String createTime, String updateTime, String isDel, String isUpdate, double billMoney, String remark);

    @Query("SELECT * FROM bill_list WHERE id = :billId")
    BillListEntity getBillListById(Integer billId);

    @Query("SELECT SUM(bill_money) FROM bill_list WHERE user_id = :userId AND strftime('%Y-%m', bill_time) = :month AND bill_type_id IN (SELECT id FROM bill_class_type WHERE bill_class_type = '支出')")
    double getMonthTotalExpense(String userId, String month);
}
