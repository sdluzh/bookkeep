package com.luzh.bookkeep.ui.account;

import android.app.Application;
import android.content.Context;
import android.content.Intent;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;

import com.luzh.bookkeep.data.DemoRepository;
import com.luzh.bookkeep.data.db.BillRepository;
import com.luzh.bookkeep.entity.AccountEntity;
import com.luzh.bookkeep.entity.AccountTransactionEntity;

import java.text.SimpleDateFormat;
import java.util.Date;

import me.luzh.mvvmhabit.base.BaseViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;
import me.luzh.mvvmhabit.bus.event.SingleLiveEvent;
import me.luzh.mvvmhabit.utils.ToastUtils;

public class AccountEditViewModel extends BaseViewModel<DemoRepository> {


    Context mContext;
    private BillRepository billRepository;

    // 数据字段
    public ObservableField<String> accountName = new ObservableField<>("");
    public ObservableField<String> accountBalance = new ObservableField<>("0.00");
    public ObservableField<String> accountRemark = new ObservableField<>("");
    public ObservableBoolean isDefault = new ObservableBoolean(false);
    public ObservableInt selectedAccountTypeIndex = new ObservableInt(0);
    public ObservableBoolean isEditMode = new ObservableBoolean(false);

    // 账户类型数组
    public String[] accountTypes = new String[]{"现金", "银行卡", "支付宝", "微信", "理财", "其他"};

    private AccountEntity existingAccount;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");


    public UIChangeObservable uc = new UIChangeObservable();


    public static class UIChangeObservable {
        public SingleLiveEvent<Integer> shotEvent = new SingleLiveEvent<>();
    }


    public AccountEditViewModel(@NonNull Application application, DemoRepository model) {
        super(application, model);
        billRepository = new BillRepository(application);

    }


    public BindingCommand backOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            finish();
        }
    });

    public void initContext(Context mContext) {
        this.mContext = mContext;
    }


    /**
     * 初始化编辑模式
     *
     * @param account 要编辑的账户实体
     */
    public void initEditModel(AccountEntity account) {
        this.existingAccount = account;
        this.isEditMode.set(true);

        // 填充现有数据
        accountName.set(account.accountName);
        accountBalance.set(String.valueOf(account.accountBalance));
        accountRemark.set(account.accountRemark != null ? account.accountRemark : "");
        isDefault.set("1".equals(account.isDefault));

        // 设置账户类型选中项
        for (int i = 0; i < accountTypes.length; i++) {
            if (accountTypes[i].equals(account.accountType)) {
                selectedAccountTypeIndex.set(i);
                break;
            }
        }
    }

    /**
     * 保存命令
     */
    public BindingCommand saveCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            if (!validateInput()) {
                return;
            }

            String time = dateFormat.format(new Date());

            if (isEditMode.get() && existingAccount != null) {
                // 编辑模式 - 更新账户
                updateAccount(time);
            } else {
                // 添加模式 - 新建账户
                createAccount(time);
            }
        }
    });

    /**
     * 删除命令（仅编辑模式）
     */
    public BindingCommand deleteCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            if (existingAccount != null) {
//                billRepository.deleteAccount(existingAccount);
//                ToastUtils.showShort("删除成功");
                deleteAccountWithTransactionRecord();

                finish();
            }
        }
    });

    /**
     * 验证输入
     */
    private boolean validateInput() {
        if (accountName.get() == null || accountName.get().trim().isEmpty()) {
            ToastUtils.showShort("请输入账户名称");
            return false;
        }

        if (accountBalance.get() == null || accountBalance.get().trim().isEmpty()) {
            ToastUtils.showShort("请输入账户余额");
            return false;
        }

        try {
            double balance = Double.parseDouble(accountBalance.get());
            if (balance < 0) {
                ToastUtils.showShort("账户余额不能为负数");
                return false;
            }
        } catch (NumberFormatException e) {
            ToastUtils.showShort("请输入有效的余额数字");
            return false;
        }

        return true;
    }

    /**
     * 创建新账户
     */
    private void createAccount(String time) {
        String userId = billRepository.getCurrentUserId();
        double balance = Double.parseDouble(accountBalance.get());

        AccountEntity account = new AccountEntity();
        account.accountName = accountName.get().trim();
        account.accountType = accountTypes[selectedAccountTypeIndex.get()];
        account.accountBalance = balance;
        account.accountIcon = ""; // 可以后续添加图标选择功能
        account.accountRemark = accountRemark.get().trim();
        account.userId = userId;

        // 如果当前账户设置为默认账户，先将其他账户的默认状态取消
        if (isDefault.get()) {
            billRepository.clearAllDefaultAccounts(userId);
            account.isDefault = "1";
        } else {
            account.isDefault = "0";
        }

        account.isDelete = "0";
        account.isHttp = "0";
        account.createTime = time;
        account.updateTime = time;

        billRepository.addAccount(account);

        // 如果初始余额大于 0，记录资金变化
        if (balance > 0) {
            recordInitialBalanceTransaction(account, balance, userId, time);
        }

        ToastUtils.showShort("添加成功");

        // 关闭页面
        finish();

    }

    /**
     * 记录初始余额的资金变化
     */
    private void recordInitialBalanceTransaction(AccountEntity account, double balance, String userId, String time) {
        AccountTransactionEntity transaction = new AccountTransactionEntity();
        transaction.accountId = account.id;
        transaction.transactionType = "initial"; // 初始入账
        transaction.amount = balance;
        transaction.balanceBefore = 0.0;
        transaction.balanceAfter = balance;
        transaction.billId = null; // 不关联账单
        transaction.remark = "账户初始化";
        transaction.userId = userId;
        transaction.createTime = time;

        billRepository.addAccountTransaction(transaction);
    }

    /**
     * 更新账户
     */
    private void updateAccount(String time) {
        String userId = billRepository.getCurrentUserId();
        double oldBalance = existingAccount.accountBalance;
        double newBalance = Double.parseDouble(accountBalance.get());
        double balanceDiff = newBalance - oldBalance;

        existingAccount.accountName = accountName.get().trim();
        existingAccount.accountType = accountTypes[selectedAccountTypeIndex.get()];
        existingAccount.accountBalance = newBalance;
        existingAccount.accountRemark = accountRemark.get().trim();

        // 如果当前账户设置为默认账户，先将其他账户的默认状态取消
        if (isDefault.get()) {
            billRepository.clearAllDefaultAccounts(userId);
            existingAccount.isDefault = "1";
        } else {
            existingAccount.isDefault = "0";
        }

        existingAccount.updateTime = time;

        billRepository.updateAccount(existingAccount);

        // 如果余额发生变化，记录资金变化
        if (balanceDiff != 0) {
            recordBalanceAdjustmentTransaction(existingAccount, oldBalance, newBalance, balanceDiff, userId, time);
        }

        ToastUtils.showShort("更新成功");

        // 关闭页面
        finish();


    }


    /**
     * 记录余额调整的资金变化
     */
    private void recordBalanceAdjustmentTransaction(AccountEntity account, double oldBalance,
                                                    double newBalance, double diff,
                                                    String userId, String time) {
        AccountTransactionEntity transaction = new AccountTransactionEntity();
        transaction.accountId = account.id;

        if (diff > 0) {
            transaction.transactionType = "adjustment_in"; // 调增
            transaction.amount = diff;
            transaction.remark = accountRemark.get().trim() + " - 余额调增";
        } else {
            transaction.transactionType = "adjustment_out"; // 调减
            transaction.amount = Math.abs(diff);
            transaction.remark = accountRemark.get().trim() + " - 余额调减";
        }

        transaction.balanceBefore = oldBalance;
        transaction.balanceAfter = newBalance;
        transaction.billId = null; // 不关联账单
        transaction.userId = userId;
        transaction.createTime = time;

        billRepository.addAccountTransaction(transaction);
    }

    /**
     * 删除账户并记录资金变化
     */
    private void deleteAccountWithTransactionRecord() {
        String userId = billRepository.getCurrentUserId();
        String time = dateFormat.format(new Date());
        double balance = existingAccount.accountBalance;

        // 如果账户还有余额，先记录资金清零的变化
        if (balance != 0) {
            recordAccountClearTransaction(existingAccount, balance, userId, time);
        }

        billRepository.deleteAccount(existingAccount);
        ToastUtils.showShort("删除成功");

        finish();
    }

    /**
     * 记录账户清零的资金变化
     */
    private void recordAccountClearTransaction(AccountEntity account, double balance,
                                               String userId, String time) {
        AccountTransactionEntity transaction = new AccountTransactionEntity();
        transaction.accountId = account.id;

        if (balance > 0) {
            transaction.transactionType = "clear_out"; // 清出
            transaction.amount = balance;
            transaction.remark = "账户删除 - 资金清出";
        } else {
            transaction.transactionType = "clear_in"; // 清入（理论上不会出现）
            transaction.amount = Math.abs(balance);
            transaction.remark = "账户删除 - 资金清入";
        }

        transaction.balanceBefore = balance;
        transaction.balanceAfter = 0.0;
        transaction.billId = null; // 不关联账单
        transaction.userId = userId;
        transaction.createTime = time;

        billRepository.addAccountTransaction(transaction);
    }

    /**
     * 获取当前用户 ID
     */
    private String getCurrentUserId() {
        // TODO: 从登录信息中获取用户 ID
        return billRepository.getUserByToken(model.getToken()).getUserId(); // 临时返回
    }


}
