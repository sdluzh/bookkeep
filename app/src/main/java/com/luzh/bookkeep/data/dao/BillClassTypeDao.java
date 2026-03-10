package com.luzh.bookkeep.data.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.luzh.bookkeep.entity.BillClassTypeEntity;

import java.util.Collection;
import java.util.List;

@Dao
public interface BillClassTypeDao {
    @Insert
    void insert(BillClassTypeEntity classType);

    @Query("SELECT * FROM bill_class_type")
    List<BillClassTypeEntity> getAllBillClassTypes();

    @Query("SELECT COUNT(*) FROM bill_class_type WHERE id = :id")
    int countClassTypeById(int id);

    @Insert
    void insert(BillClassTypeEntity[] array);


    @Query("SELECT * FROM bill_class_type WHERE bill_class_type = :type")
    List<BillClassTypeEntity> loadAllCategory(String type);


    @Query("SELECT * FROM bill_class_type WHERE bill_class_type = :type ORDER BY soft ASC")
    List<BillClassTypeEntity> loadAllCategoryByType(String type);

    @Query("SELECT * FROM bill_class_type WHERE bill_name = :classType")
    BillClassTypeEntity getCillClassTypeByName(String classType);

    @Query("SELECT bill_class_name FROM bill_class_type WHERE id = :billTypeId")
    String getCillClassTypeById(int billTypeId);

    @Query("SELECT * FROM bill_class_type WHERE id = :billTypeId")
    BillClassTypeEntity getBillClassTypeById(int billTypeId);
    @Query("SELECT bill_class_type FROM bill_class_type WHERE id = :billTypeId")
    String getCillClassTypeByTypeId(int billTypeId);

    @Query("SELECT bill_class_name FROM bill_class_type WHERE id = :billTypeId")
    String getCategoryNameById(int billTypeId);

    @Delete
    void delete(BillClassTypeEntity entity);

    @Update
    void update(BillClassTypeEntity entity);


}

