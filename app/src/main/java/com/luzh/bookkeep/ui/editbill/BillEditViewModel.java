package com.luzh.bookkeep.ui.editbill;

import android.app.Application;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;

import com.luzh.bookkeep.data.DemoRepository;
import com.luzh.bookkeep.data.db.BillRepository;
import com.luzh.bookkeep.entity.AccountEntity;
import com.luzh.bookkeep.entity.AccountTransactionEntity;
import com.luzh.bookkeep.entity.BillClassTypeEntity;
import com.luzh.bookkeep.entity.BillListEntity;
import com.luzh.bookkeep.javabean.ClassTypeBean;
import com.luzh.bookkeep.ui.addbill.dialog.BillAddAccountClassXpopup;
import com.luzh.bookkeep.ui.addbill.dialog.BillAddSelectXpopup;
import com.luzh.bookkeep.ui.addbill.dialog.OnBillAddAccountListener;
import com.lxj.xpopup.XPopup;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import me.luzh.mvvmhabit.base.BaseViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;
import me.luzh.mvvmhabit.utils.ToastUtils;

public class BillEditViewModel extends BaseViewModel<DemoRepository> {

    Context mContext;
    private BillRepository billRepository;

    // 数据字段
    public ObservableField<String> billMoney = new ObservableField<>("");
    public ObservableField<String> billRemark = new ObservableField<>("");
    public ObservableField<String> billTime = new ObservableField<>("");
    public ObservableField<String> billAccount = new ObservableField<>("");
    public ObservableField<String> billCategory = new ObservableField<>("");

    // 原始账单数据
    private BillListEntity originalBill;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    // 编辑模式标志
    public boolean isEditMode = false;

    private Calendar selectedDateTime = Calendar.getInstance();
    private SimpleDateFormat billTimeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);

    public AccountEntity selectedAccount;
    public BillClassTypeEntity mBillClassTypeEntity;

    public String type = "支出";


    public BillEditViewModel(@NonNull Application application, DemoRepository model) {
        super(application, model);
        billRepository = new BillRepository(application);
    }

    /**
     * 初始化编辑数据
     */
    public void initEditData(BillListEntity bill) {
        this.originalBill = bill;
        this.isEditMode = true;

        // 填充数据
        billMoney.set(String.valueOf(bill.billMoney));
        billRemark.set(bill.remark != null ? bill.remark : "");
        billTime.set(bill.billTime);
        Log.i("BillEditViewModel", "账单：" + bill.toString());

        // 加载账户信息
        if (bill.accountId != null) {
            AccountEntity account = billRepository.getAccountById(bill.accountId);
            if (account != null) {
                billAccount.set(account.accountName);
            }
        }

        // 加载分类信息
        BillClassTypeEntity category = billRepository.getBillClassTypeById(bill.billTypeId);
        if (category != null) {
            billCategory.set(category.billClassName + " - " + category.billName);
            type = category.billClassType;
        }
    }

    /**
     * 返回命令
     */
    public BindingCommand backOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            finish();
        }
    });

    /**
     * 保存命令
     */
    public BindingCommand saveCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            if (!validateInput()) {
                return;
            }

            if (isEditMode && originalBill != null) {
                updateBill();
            }
        }
    });

    /**
     * 删除命令
     */
    public BindingCommand deleteCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            if (originalBill != null) {
                deleteBill();
            }
        }
    });



    public BindingCommand accountOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            showAccountSelectDialog();
        }
    });

    public BindingCommand timeOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            showDatePicker();
        }
    });

    public BindingCommand categoryOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            showAccountAddClassDialog(type);
        }
    });
    /**
     * 验证输入
     */
    private boolean validateInput() {
        if (billMoney.get() == null || billMoney.get().trim().isEmpty()) {
            ToastUtils.showShort("请输入金额");
            return false;
        }

        try {
            double money = Double.parseDouble(billMoney.get());
            if (money <= 0) {
                ToastUtils.showShort("金额必须大于 0");
                return false;
            }
        } catch (NumberFormatException e) {
            ToastUtils.showShort("请输入有效的金额数字");
            return false;
        }

        return true;
    }

    /**
     * 更新账单
     */
    private void updateBill() {
        try {
            boolean hasChanges = false;
            boolean accountChanged = false;
            boolean moneyChanged = false;
            
            // 获取原始账单的分类类型
            int originalBillType = billRepository.getCillClassTypeByTypeId(originalBill.billTypeId);
            
            // 检查金额是否改变
            double newMoney = Double.parseDouble(billMoney.get());
            if (originalBill.billMoney != newMoney) {
                moneyChanged = true;
                hasChanges = true;
            }
            
            // 检查账户是否改变
            if (selectedAccount != null) {
                if (originalBill.accountId == null || !originalBill.accountId.equals(selectedAccount.id)) {
                    accountChanged = true;
                    hasChanges = true;
                }
            } else if (originalBill.accountId != null) {
                accountChanged = true;
                hasChanges = true;
            }
            
            // 检查分类类型是否改变（收入/支出）
            boolean typeChanged = false;
            if (mBillClassTypeEntity != null) {
                int newType = mBillClassTypeEntity.billClassType.equals("支出") ? 
                              BillClassTypeEntity.TYPE_EXPENSE : BillClassTypeEntity.TYPE_INCOME;
                if (originalBillType != newType) {
                    typeChanged = true;
                    hasChanges = true;
                }
            }
            
            // 检查备注是否改变
            String newRemark = billRemark.get().trim();
            if ((originalBill.remark == null && newRemark != null && !newRemark.isEmpty()) ||
                (originalBill.remark != null && !originalBill.remark.equals(newRemark))) {
                hasChanges = true;
            }
            
            // 检查时间是否改变
            String newTime = billTime.get();
            boolean timeChanged = false;
            if (newTime != null && !newTime.isEmpty() && 
                (originalBill.billTime == null || !originalBill.billTime.equals(newTime))) {
                timeChanged = true;
                hasChanges = true;
            }
            
            // 如果没有变化，直接返回
            if (!hasChanges) {
                ToastUtils.showShort("数据没有变化");
                finish();
                return;
            }
            
            // 如果账户或类型改变，需要先处理原账户的余额和交易记录
            if ((accountChanged || typeChanged || moneyChanged) && originalBill.accountId != null) {
                // 从原账户恢复余额并删除交易记录
                restoreOriginalAccountBalance(originalBill);
            }
            
            // 更新账单基本数据
            originalBill.billMoney = newMoney;
            originalBill.remark = newRemark;
            originalBill.updateTime = dateFormat.format(new Date());
            
            // 更新日期时间为用户选择的时间
            if (timeChanged && newTime != null && !newTime.isEmpty()) {
                originalBill.billTime = newTime;
            }
            
            // 如果选择了新账户，更新账户 ID
            if (selectedAccount != null && accountChanged) {
                originalBill.accountId = selectedAccount.id;
            }
            
            // 如果选择了新分类，更新分类 ID
            if (mBillClassTypeEntity != null) {
                originalBill.billTypeId = mBillClassTypeEntity.id;
            }
            
            // 更新账单记录
            billRepository.updateBill(originalBill);
            
            // 如果有账户，更新新账户的余额并创建交易记录
            if (originalBill.accountId != null && (accountChanged || typeChanged || moneyChanged)) {
                updateAccountBalanceAndCreateTransaction(originalBill);
            }
            
            ToastUtils.showShort("更新成功");
            finish();
        } catch (Exception e) {
            e.printStackTrace();
            ToastUtils.showShort("更新失败：" + e.getMessage());
        }
    }

    /**
     * 恢复原账户余额（用于修改账户时）
     */
    private void restoreOriginalAccountBalance(BillListEntity bill) {
        AccountEntity account = billRepository.getAccountById(bill.accountId);
        if (account == null) {
            return;
        }

        int billType = billRepository.getCillClassTypeByTypeId(bill.billTypeId);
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
        billRepository.updateAccount(account);

        // 删除对应的交易记录
        AccountTransactionEntity transaction = billRepository.getAccountTransactionByBillId(bill.id);
        if (transaction != null) {
            billRepository.deleteAccountTransactionById(transaction.id);
        }
    }

    /**
     * 更新账户余额并创建交易记录（用于修改账单时）
     */
    private void updateAccountBalanceAndCreateTransaction(BillListEntity bill) {
        AccountEntity account = billRepository.getAccountById(bill.accountId);
        if (account == null) {
            return;
        }

        int billType = billRepository.getCillClassTypeByTypeId(bill.billTypeId);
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
        billRepository.updateAccount(account);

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
        billRepository.addAccountTransaction(transaction);
    }

    /**
     * 删除账单
     */
    private void deleteBill() {
        try {
            // 使用带余额恢复的删除方法
            billRepository.deleteBillWithBalanceRestore(originalBill);

            ToastUtils.showShort("删除成功");
            finish();
        } catch (Exception e) {
            e.printStackTrace();
            ToastUtils.showShort("删除失败：" + e.getMessage());
        }
    }





    //    // 第一步：显示日期选择器
    private void showDatePicker() {
        int year = selectedDateTime.get(Calendar.YEAR);
        int month = selectedDateTime.get(Calendar.MONTH);
        int day = selectedDateTime.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                mContext,
                (view, year1, month1, dayOfMonth) -> {
                    // 设置选择的日期
                    selectedDateTime.set(year1, month1, dayOfMonth);
//                    // 日期选择后，弹出时间选择器
                    showTimePicker();
                    // 格式化并显示
//                    displaySelectedDateTime();

                },
                year, month, day
        );
        datePickerDialog.show();
    }
    // 第二步：显示时间选择器
    private void showTimePicker() {
        int hour = selectedDateTime.get(Calendar.HOUR_OF_DAY);
        int minute = selectedDateTime.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(
                mContext,
                (view, hourOfDay, minute1) -> {
                    // 设置选择的时间
                    selectedDateTime.set(Calendar.HOUR_OF_DAY, hourOfDay);
                    selectedDateTime.set(Calendar.MINUTE, minute1);

                    // 格式化并显示
                    displaySelectedDateTime();
                },
                hour, minute, false); // true 表示 24 小时制
        timePickerDialog.show();
    }
    // 格式化并显示选择的日期时间
    private void displaySelectedDateTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.CHINA);
        String dateTimeStr = sdf.format(selectedDateTime.getTime());
//        textViewSelectedDateTime.setText("你选择的时间是：\n" + dateTimeStr);
//        batteryTimes.set(dateTimeStr);
        billTime.set(dateTimeStr);
//        // 可选：Toast 提示
        ToastUtils.showShort("已选择: " + dateTimeStr);
    }



    /**
     * 显示账户选择弹窗
     */
    public void showAccountSelectDialog() {
        List<AccountEntity> accounts = billRepository.getAllAccounts();

        if (accounts == null || accounts.isEmpty()) {
            ToastUtils.showShort("请先添加账户！");
            return;
        }

        new XPopup.Builder(mContext)
                .dismissOnBackPressed(false)
                .dismissOnTouchOutside(false)
                .asCustom(new BillAddSelectXpopup(mContext, accounts, new OnBillAddAccountListener() {
                    @Override
                    public void onSuccess(Object o) {
                        AccountEntity account = (AccountEntity) o;
                        selectedAccount = account;
                        billAccount.set(account.accountName);
                    }
                })).show();
    }


    public void showAccountAddClassDialog(String SortStr){



        List<ClassTypeBean> billClassBeanList = billRepository.getGroupedClassTypes(SortStr.equals("支出") ? BillClassTypeEntity.TYPE_EXPENSE : BillClassTypeEntity.TYPE_INCOME);


        new XPopup.Builder(mContext)
                .dismissOnBackPressed(false)//点击返回不能取消弹窗
                .dismissOnTouchOutside(false)//点击空白处不能取消弹窗
                .asCustom(new BillAddAccountClassXpopup(mContext,billClassBeanList, new OnBillAddAccountListener() {

                    @Override
                    public void onSuccess(Object o) {

                        BillClassTypeEntity billClassTypeEntity = (BillClassTypeEntity) o;
                        billCategory.set(billClassTypeEntity.billClassName + "-" + billClassTypeEntity.billName);
                        mBillClassTypeEntity = billClassTypeEntity;

                    }
                })).show();
    }


    public void initContext( Context mContext) {
        this.mContext = mContext;
    }
}
