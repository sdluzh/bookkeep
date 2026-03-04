
package com.luzh.bookkeep.data.db;

import android.content.Context;


import com.luzh.bookkeep.entity.AccountEntity;
import com.luzh.bookkeep.entity.BillBook;
import com.luzh.bookkeep.entity.BillClassTypeEntity;
import com.luzh.bookkeep.entity.BillListEntity;
import com.luzh.bookkeep.entity.UserEntity;
import com.luzh.bookkeep.javabean.ClassTypeBean;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import me.luzh.mvvmhabit.utils.StringUtils;

public class BillRepository {

    private final AppDatabase db;

    public BillRepository(Context context) {
        db = AppDatabase.getInstance(context);
    }

    public void addBill(BillListEntity bill) {
        db.billListDao().insert(bill);
    }

    public List<BillListEntity> getBills() {
        return db.billListDao().getAll();
    }


    public void addLogin(String userName, String userPwd,String userId, String token,String isUpdate) {
        userName = StringUtils.isEmpty(userName) ? "" : userName;
        userPwd = StringUtils.isEmpty(userPwd) ? "" : userPwd;
        userId = StringUtils.isEmpty(userId) ? "" : userId;
        token = StringUtils.isEmpty(token) ? "" : token;
        String time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());

        UserEntity userByNameEntity = db.userDao().getUserByName(userName,userPwd);

        db.userDao().setUserIsSetOut();
        if (userByNameEntity != null) {
            db.userDao().UpdateUserById(userByNameEntity.id,userName, userPwd, userId, token,"0", time);
        }else {
            UserEntity user = new UserEntity(userId,userName, userPwd,"","", "", token, "", "0", "", isUpdate, time, "");
            db.userDao().insert(user);

            userByNameEntity = db.userDao().getUserByName(userName,userPwd);
            db.billBookDao().insert(new BillBook(0, "默认账本", "", 1, "0", userByNameEntity.id+"", "", time, ""));
        }
    }

    public List<BillClassTypeEntity> loadAllCategory(int  type) {
        return db.billClassTypeDao().loadAllCategory(type ==  BillClassTypeEntity.TYPE_EXPENSE ? "支出": "收入");
    }


    public List<ClassTypeBean> getGroupedClassTypes(int type) {
        String classType = type == BillClassTypeEntity.TYPE_EXPENSE ? "支出" : "收入";
        List<BillClassTypeEntity> entities = db.billClassTypeDao().loadAllCategoryByType(classType);

        // 按 bill_class_name 分组
        Map<String, List<BillClassTypeEntity>> groupedMap = new LinkedHashMap<>();
        for (BillClassTypeEntity entity : entities) {
            String className = entity.billClassName;
            if (!groupedMap.containsKey(className)) {
                groupedMap.put(className, new ArrayList<>());
            }
            groupedMap.get(className).add(entity);
        }

        // 转换为 ClassTypeBean 列表
        List<ClassTypeBean> result = new ArrayList<>();
        for (Map.Entry<String, List<BillClassTypeEntity>> entry : groupedMap.entrySet()) {
            ClassTypeBean bean = new ClassTypeBean(entry.getKey(), entry.getValue());
            result.add(bean);
        }

        return result;
    }

    public BillClassTypeEntity getCillClassTypeByName(String classType) {
        return db.billClassTypeDao().getCillClassTypeByName(classType);
    }

    public BillBook getBookNameByName(String s) {
        UserEntity userOnLine = db.userDao().getUserOnLine();
        return db.billBookDao().getBookNameByName(userOnLine.id,s);
    }
    public BillClassTypeEntity getBillClassTypeById(int billTypeId) {
        return  db.billClassTypeDao().getBillClassTypeById(billTypeId);
    }
    public int getCillClassTypeByTypeId(int billTypeId) {
        String cillClassTypeByTypeId = db.billClassTypeDao().getCillClassTypeByTypeId(billTypeId);
        return cillClassTypeByTypeId == null ? 0 : cillClassTypeByTypeId.equals("支出") ? BillClassTypeEntity.TYPE_EXPENSE : BillClassTypeEntity.TYPE_INCOME;
    }

    public String getCategoryNameById(int billTypeId) {
        return db.billClassTypeDao().getCategoryNameById(billTypeId);
    }


    // 资产相关方法
    public void addAccount(AccountEntity account) {
        db.accountDao().insert(account);
    }

    public List<AccountEntity> getAllAccounts() {
        return db.accountDao().getAll();
    }

    public List<AccountEntity> getAccountsByUserId(String userId) {
        return db.accountDao().getByUserId(userId);
    }

    public List<AccountEntity> getAccountsByType(String type) {
        return db.accountDao().getByType(type);
    }

    public double getTotalBalance() {
        return db.accountDao().getTotalBalance();
    }

    public double getBalanceByType(String type) {
        return db.accountDao().getBalanceByType(type);
    }

    public void updateAccount(AccountEntity account) {
        db.accountDao().update(account);
    }

    public void deleteAccount(AccountEntity account) {
        db.accountDao().delete(account);
    }

    public void deleteAccountById(int id) {
        db.accountDao().deleteById(id);
    }

    public UserEntity getUserByToken(String token) {
        return db.userDao().getUserByToken(token);
    }

    public AccountEntity getFirstAccountByType(String type) {
        List<AccountEntity> accounts = db.accountDao().getByType(type);
        if (accounts != null && !accounts.isEmpty()) {
            return accounts.get(0);
        }
        return db.accountDao().getFirstAccountByType(type);
    }
}
