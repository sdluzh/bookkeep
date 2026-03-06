package com.luzh.bookkeep.ui.editbill;

import android.app.Application;
import android.content.Context;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;

import com.luzh.bookkeep.data.DemoRepository;
import com.luzh.bookkeep.data.db.BillRepository;
import com.luzh.bookkeep.entity.AccountEntity;
import com.luzh.bookkeep.entity.BillClassTypeEntity;
import com.luzh.bookkeep.entity.BillListEntity;

import java.text.SimpleDateFormat;
import java.util.Date;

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
            originalBill.billMoney = Double.parseDouble(billMoney.get());
            originalBill.remark = billRemark.get().trim();
            originalBill.updateTime = dateFormat.format(new Date());

            billRepository.updateBill(originalBill);

            ToastUtils.showShort("更新成功");
            finish();
        } catch (Exception e) {
            e.printStackTrace();
            ToastUtils.showShort("更新失败：" + e.getMessage());
        }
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
}
