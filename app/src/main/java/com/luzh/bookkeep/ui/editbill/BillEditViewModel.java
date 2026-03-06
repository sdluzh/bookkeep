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
