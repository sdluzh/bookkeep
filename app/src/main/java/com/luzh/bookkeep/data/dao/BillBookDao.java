package com.luzh.bookkeep.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.luzh.bookkeep.entity.BillBook;

import java.util.List;

@Dao
public interface BillBookDao {
    @Insert
    void insert(BillBook billType);

    @Query("SELECT * FROM bill_book_name")
    List<BillBook> getAllBillBooks();

    @Insert
    void insert(BillBook[] array);


    @Query("SELECT * FROM bill_book_name WHERE user_id = :id AND bill_book_name = :s")
    BillBook getBookNameByName(Integer id, String s);
}
