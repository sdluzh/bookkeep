
package com.luzh.bookkeep.data.db;

import android.content.Context;
import android.util.Log;


import com.luzh.bookkeep.entity.AccountEntity;
import com.luzh.bookkeep.entity.AccountTransactionEntity;
import com.luzh.bookkeep.entity.BillBook;
import com.luzh.bookkeep.entity.BillClassTypeEntity;
import com.luzh.bookkeep.entity.BillListEntity;
import com.luzh.bookkeep.entity.BudgetEntity;
import com.luzh.bookkeep.entity.ReminderEntity;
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
        Log.d("addBill", "bill: " + bill.toString());
//        db.billListDao().insert(bill);
        long billId = db.billListDao().insert(bill);
        // long 转 int
        bill.id = (int) billId;
        // 如果有关联账户，更新账户余额并记录变动
        if (bill.accountId != null) {
            updateAccountBalanceAndCreateTransaction(bill);
        }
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



    public void deleteAccountById(int id) {
        db.accountDao().deleteById(id);
    }

    public UserEntity getUserByToken(String token) {
        return db.userDao().getUserByToken(token);
    }

    public List<AccountTransactionEntity> getAccountTransactionsByAccountId(int accountId) {
        return db.accountTransactionDao().getByAccountId(accountId);
    }


    /**
     * 获取当前登录用户 ID
     */
    public String getCurrentUserId() {
        UserEntity user = db.userDao().getUserOnLine();
        if (user != null) {
            return user.id + "";
        }
        // 如果没有在线用户，返回默认值或抛出异常
        return "0";
    }


    /**
     * 更新账户余额并创建交易记录
     */
    private void updateAccountBalanceAndCreateTransaction(BillListEntity bill) {
        AccountEntity account = db.accountDao().getById(bill.accountId);
        if (account == null) {
            return;
        }

        int billType = getCillClassTypeByTypeId(bill.billTypeId);
        double currentBalance = account.accountBalance;
        double newBalance = currentBalance;
        String transactionType = "";

        // 根据账单类型计算新余额
        if (billType == BillClassTypeEntity.TYPE_INCOME) { // 收入
            newBalance = currentBalance + bill.billMoney;
            transactionType = "income";
        } else if (billType == BillClassTypeEntity.TYPE_EXPENSE) { // 支出
            newBalance = currentBalance - bill.billMoney;
            transactionType = "expense";
        }

        // 更新账户余额
        account.accountBalance = newBalance;
        db.accountDao().update(account);

        // 创建交易记录
        String time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        AccountTransactionEntity transaction = new AccountTransactionEntity(
                bill.accountId,
                transactionType,
                bill.billMoney,
                currentBalance,
                newBalance,
                bill.id,
                bill.remark,
                bill.userId,
                time
        );
        db.accountTransactionDao().insert(transaction);
    }

    public void deleteBill(BillListEntity bill) {
        // 如果有交易记录，先恢复账户余额
        if (bill.accountId != null) {
            restoreAccountBalance(bill);
        }
        db.billListDao().delete(bill.id);
    }

    /**
     * 恢复账户余额（删除账单时调用）
     */
    private void restoreAccountBalance(BillListEntity bill) {
        AccountEntity account = db.accountDao().getById(bill.accountId);
        if (account == null) {
            return;
        }

        int billType = getCillClassTypeByTypeId(bill.billTypeId);
        double currentBalance = account.accountBalance;
        double newBalance = currentBalance;

        // 反向操作恢复余额
        if (billType == BillClassTypeEntity.TYPE_INCOME) { // 收入，删除时减少
            newBalance = currentBalance - bill.billMoney;
        } else if (billType == BillClassTypeEntity.TYPE_EXPENSE) { // 支出，删除时增加
            newBalance = currentBalance + bill.billMoney;
        }

        // 更新账户余额
        account.accountBalance = newBalance;
        db.accountDao().update(account);

        // 删除对应的交易记录
        AccountTransactionEntity transaction = db.accountTransactionDao().getByBillId(bill.id);
        if (transaction != null) {
            db.accountTransactionDao().deleteById(transaction.id);
        }
    }

    public void addAccountTransaction(AccountTransactionEntity transaction) {
        db.accountTransactionDao().insert(transaction);
    }


    /**
     * 清除所有账户的默认状态
     * @param userId 用户 ID
     */
    public void clearAllDefaultAccounts(String userId) {
        List<AccountEntity> allAccounts = db.accountDao().getByUserId(userId);
        for (AccountEntity account : allAccounts) {
            if ("1".equals(account.isDefault)) {
                account.isDefault = "0";
                db.accountDao().update(account);
            }
        }
    }

    public void deleteAccount(AccountEntity account) {
        // 如果删除的是默认账户，需要设置另一个账户为默认账户
        if ("1".equals(account.isDefault)) {
            setAnotherAccountAsDefault(account.userId, account.id);
        }
        db.accountDao().delete(account);
    }

    /**
     * 设置另一个账户为默认账户
     * @param userId 用户 ID
     * @param excludeId 要排除的账户 ID（被删除的账户）
     */
    private void setAnotherAccountAsDefault(String userId, int excludeId) {
        List<AccountEntity> allAccounts = db.accountDao().getByUserId(userId);
        for (AccountEntity account : allAccounts) {
            if (account.id != excludeId) {
                account.isDefault = "1";
                db.accountDao().update(account);
                break; // 只设置第一个找到的账户为默认
            }
        }
    }


    public AccountEntity getDefaultAccount(String userId) {
        return db.accountDao().getDefaultAccount(userId);
    }

    public AccountEntity getFirstAccountByType(String type) {
        return db.accountDao().getFirstAccountByType(type);
    }





    /**
     * 删除账单并恢复账户余额
     */
    public void deleteBillWithBalanceRestore(BillListEntity bill) {
        if (bill.accountId != null) {
            restoreAccountBalance(bill);
        }
        db.billListDao().delete(bill.id);
    }


    public List<AccountTransactionEntity> getAccountTransactionsAll() {
        return db.accountTransactionDao().getAll();
    }

    public AccountEntity getAccountById(Integer accountId) {
        return db.accountDao().getById(accountId);
    }

    public void updateBill(BillListEntity originalBill) {
        db.billListDao().update(
                originalBill.billTypeId,
                originalBill.billListId,
                originalBill.billTime,
                originalBill.billBookId,
                originalBill.id,
                originalBill.accountId,
                originalBill.billPhoto,
                originalBill.billPhotoLocal,
                originalBill.userId,
                originalBill.appId,
                originalBill.createTime,
                originalBill.updateTime,
                originalBill.isDel,
                originalBill.isUpdate,
                originalBill.billMoney,
                originalBill.remark != null ? originalBill.remark : ""
        );
    }

    public AccountTransactionEntity getAccountTransactionByBillId(Integer id) {
        return db.accountTransactionDao().getByBillId(id);
    }

    public void deleteAccountTransactionById(Integer id) {
        db.accountTransactionDao().deleteById(id);
    }

    public BillListEntity getBillById(Integer billId) {
        return db.billListDao().getBillListById(billId);
    }

    public BudgetEntity getBudgetByMonth(String userId, String month) {
        return db.budgetDao().getBudgetByMonth(userId, month);
    }

    public void addBudget(BudgetEntity budget) {
        db.budgetDao().insert(budget);
    }

    public void updateBudget(BudgetEntity budget) {
        db.budgetDao().update(budget);
    }

    public double getMonthTotalExpense(String userId, String month) {
        return db.billListDao().getMonthTotalExpense(userId, month);
    }

    public void deleteCategory(BillClassTypeEntity entity) {
        db.billClassTypeDao().delete(entity);
    }

    public void updateCategory(BillClassTypeEntity entity) {
        db.billClassTypeDao().update(entity);
    }

    public void addCategory(BillClassTypeEntity entity) {
        db.billClassTypeDao().insert(entity);
    }

    public List<ReminderEntity> getRemindersByUserId(String userId) {
        return db.reminderDao().getAllByUserId(userId);
    }

    public long addReminder(ReminderEntity reminder) {
        return db.reminderDao().insert(reminder);
    }

    public void updateReminder(ReminderEntity reminder) {
        db.reminderDao().update(reminder);
    }

    public void deleteReminder(ReminderEntity reminder) {
        db.reminderDao().delete(reminder);
    }

    public void updateReminderEnabled(int id, boolean enabled) {
        db.reminderDao().updateEnabled(id, enabled);
    }
}
