package com.luzh.bookkeep.ui.mi.budget;

import android.app.Application;
import android.text.TextUtils;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;

import com.luzh.bookkeep.data.db.BillRepository;
import com.luzh.bookkeep.entity.BudgetEntity;

import java.text.SimpleDateFormat;
import java.util.Date;

import me.luzh.mvvmhabit.base.BaseModel;
import me.luzh.mvvmhabit.base.BaseViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;
import me.luzh.mvvmhabit.bus.event.SingleLiveEvent;

public class BudgetViewModel extends BaseViewModel {

    private BillRepository billRepository;

    public ObservableField<String> monthBudget = new ObservableField<>("0.00");
    public ObservableField<String> usedBudget = new ObservableField<>("0.00");
    public ObservableField<String> remainingBudget = new ObservableField<>("0.00");
    public ObservableField<String> budgetPercent = new ObservableField<>("0%");

    public SingleLiveEvent<Boolean> requestCameraPermissions = new SingleLiveEvent<>();
    public SingleLiveEvent<String> loadUrlEvent = new SingleLiveEvent<>();
    public SingleLiveEvent<String> toastEvent = new SingleLiveEvent<>();

    private BudgetEntity currentBudget;

    public BudgetViewModel(@NonNull Application application) {
        super(application);
    }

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

    public void loadData() {
        String userId = billRepository.getCurrentUserId();
        String month = new SimpleDateFormat("yyyy-MM").format(new Date());
        
        currentBudget = billRepository.getBudgetByMonth(userId, month);
        
        if (currentBudget != null) {
            monthBudget.set(String.format("%.2f", currentBudget.amount));
            calculateBudget();
        }
    }

    private void saveBudget() {
        String budgetStr = monthBudget.get();
        if (TextUtils.isEmpty(budgetStr) || "0.00".equals(budgetStr)) {
            toastEvent.setValue("请输入预算金额");
            return;
        }

        double budgetAmount = Double.parseDouble(budgetStr);
        String userId = billRepository.getCurrentUserId();
        String month = new SimpleDateFormat("yyyy-MM").format(new Date());
        String time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());

        if (currentBudget == null) {
            BudgetEntity newBudget = new BudgetEntity();
            newBudget.userId = userId;
            newBudget.month = month;
            newBudget.amount = budgetAmount;
            newBudget.createTime = time;
            newBudget.updateTime = time;
            billRepository.addBudget(newBudget);
            toastEvent.setValue("预算设置成功");
        } else {
            currentBudget.amount = budgetAmount;
            currentBudget.updateTime = time;
            billRepository.updateBudget(currentBudget);
            toastEvent.setValue("预算更新成功");
        }

        calculateBudget();
    }

    private void calculateBudget() {
        double budget = Double.parseDouble(monthBudget.get());
        double used = billRepository.getMonthTotalExpense(billRepository.getCurrentUserId(), 
                new SimpleDateFormat("yyyy-MM").format(new Date()));
        
        usedBudget.set(String.format("%.2f", used));
        remainingBudget.set(String.format("%.2f", budget - used));
        
        double percent = budget > 0 ? (used / budget * 100) : 0;
        budgetPercent.set(String.format("%.1f%%", percent));
    }
}
