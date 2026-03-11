package com.luzh.bookkeep.ui.mi.budget;

import android.app.Application;
import android.text.TextUtils;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;

import com.luzh.bookkeep.data.db.BillRepository;
import com.luzh.bookkeep.entity.BudgetEntity;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import me.luzh.mvvmhabit.base.BaseModel;
import me.luzh.mvvmhabit.base.BaseViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;
import me.luzh.mvvmhabit.bus.event.SingleLiveEvent;
import me.luzh.mvvmhabit.utils.ToastUtils;

public class BudgetViewModel extends BaseViewModel {

    private BillRepository billRepository;

    public ObservableField<String> monthBudget = new ObservableField<>("0.00");
    public ObservableField<String> usedBudget = new ObservableField<>("0.00");
    public ObservableField<String> remainingBudget = new ObservableField<>("0.00");
    public ObservableField<String> budgetPercent = new ObservableField<>("0%");
    public ObservableField<String> dailyAverage = new ObservableField<>("0.00");
    public ObservableField<String> currentMonth = new ObservableField<>("");
    public ObservableField<String> warningPercent = new ObservableField<>("80");
    public ObservableInt budgetProgress = new ObservableInt(0);


    private BudgetEntity currentBudget;
    private Calendar calendar = Calendar.getInstance();


    public BudgetViewModel(@NonNull Application application, BaseModel model) {
        super(application, model);
        billRepository = new BillRepository(getApplication());
    }

    public BindingCommand backOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            finish();
        }
    });

    public BindingCommand saveBudgetCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            saveBudget();
        }
    });

    public BindingCommand prevMonthCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            calendar.add(Calendar.MONTH, -1);
            updateMonthDisplay();
            loadData();
        }
    });

    public BindingCommand nextMonthCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            calendar.add(Calendar.MONTH, 1);
            updateMonthDisplay();
            loadData();
        }
    });

    public void updateMonthDisplay() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy 年 MM 月", Locale.CHINA);
        currentMonth.set(sdf.format(calendar.getTime()));
    }

    public void loadData() {
        String userId = billRepository.getCurrentUserId();
        String month = new SimpleDateFormat("yyyy-MM").format(calendar.getTime());
        
        currentBudget = billRepository.getBudgetByMonth(userId, month);
        
        if (currentBudget != null) {
            monthBudget.set(String.format("%.2f", currentBudget.amount));
        } else {
            monthBudget.set("0.00");
        }
        
        calculateBudget();
    }

    private void saveBudget() {
        String budgetStr = monthBudget.get();
        if (TextUtils.isEmpty(budgetStr) || "0.00".equals(budgetStr)) {
            ToastUtils.showShort("请输入预算金额");
            return;
        }

        double budgetAmount = Double.parseDouble(budgetStr);
        String userId = billRepository.getCurrentUserId();
        String month = new SimpleDateFormat("yyyy-MM").format(new Date());
        String time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());

        if (currentBudget == null) {
            BudgetEntity newBudget = new BudgetEntity();
            newBudget.userId = userId;
            newBudget.month = getMonthFromDisplay();
            newBudget.amount = budgetAmount;
            newBudget.createTime = time;
            newBudget.updateTime = time;
            Log.d("BudgetViewModel", "addBudget: " + newBudget.toString());
            billRepository.addBudget(newBudget);
            ToastUtils.showShort("预算设置成功");
        } else {
            currentBudget.amount = budgetAmount;
            currentBudget.updateTime = time;
            Log.d("BudgetViewModel", "updateBudget: " + currentBudget.toString());
            billRepository.updateBudget(currentBudget);
            ToastUtils.showShort("预算更新成功");
        }

        loadData();
    }

    private String getMonthFromDisplay() {
        String displayMonth = currentMonth.get();
        if (TextUtils.isEmpty(displayMonth)) {
            return new SimpleDateFormat("yyyy-MM").format(calendar.getTime());
        }

        try {
            SimpleDateFormat displayFormat = new SimpleDateFormat("yyyy 年 MM 月", Locale.CHINA);
            Date date = displayFormat.parse(displayMonth);
            SimpleDateFormat storageFormat = new SimpleDateFormat("yyyy-MM", Locale.US);
            return storageFormat.format(date);
        } catch (Exception e) {
            e.printStackTrace();
            return new SimpleDateFormat("yyyy-MM").format(calendar.getTime());
        }
    }

    private void calculateBudget() {
        double budget = Double.parseDouble(monthBudget.get());
        String userId = billRepository.getCurrentUserId();
        String month = new SimpleDateFormat("yyyy-MM").format(calendar.getTime());
        double used = billRepository.getMonthTotalExpense(userId, month);
        
        usedBudget.set(String.format("%.2f", used));
        remainingBudget.set(String.format("%.2f", (budget - used) > 0 ? (budget - used) : 0));
        
        double percent = budget > 0 ? (used / budget * 100) : 0;
        int progress = (int) Math.min(percent, 100);
        budgetProgress.set(progress);
        budgetPercent.set(String.format("%.1f%%", percent));
        
        // 计算日均剩余
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(System.currentTimeMillis());
        int dayOfMonth = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
        int currentDay = cal.get(Calendar.DAY_OF_MONTH);
        int remainingDays = dayOfMonth - currentDay;
        
        double dailyAvg = remainingDays > 0 ? (budget - used) / remainingDays : 0;
        dailyAverage.set(String.format("%.2f", dailyAvg > 0 ? dailyAvg : 0));
    }
}
