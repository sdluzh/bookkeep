package com.luzh.bookkeep.app;

import android.annotation.SuppressLint;
import android.app.Application;

import com.luzh.bookkeep.data.DemoRepository;
import com.luzh.bookkeep.ui.account.AccountEditViewModel;
import com.luzh.bookkeep.ui.account.transaction.TransactionViewModel;
import com.luzh.bookkeep.ui.addbill.BillAddViewModel;
import com.luzh.bookkeep.ui.editbill.BillEditViewModel;
import com.luzh.bookkeep.ui.login.LoginViewModel;
import com.luzh.bookkeep.ui.main.MainViewModel;
import com.luzh.bookkeep.ui.main.fragment.AccountFragmentViewModel;
import com.luzh.bookkeep.ui.main.fragment.BillListFragmentViewModel;
import com.luzh.bookkeep.ui.main.fragment.BillReportFragmentViewModel;
import com.luzh.bookkeep.ui.main.fragment.MiFragmentViewModel;
import com.luzh.bookkeep.ui.mi.budget.BudgetViewModel;
import com.luzh.bookkeep.ui.mi.classmamagent.ClassManagentViewModel;
import com.luzh.bookkeep.ui.mi.classmamagent.edit.CategoryEditViewModel;
import com.luzh.bookkeep.ui.mi.notification.NotificationViewModel;
import com.luzh.bookkeep.ui.mi.reminder.ReminderViewModel;
import com.luzh.bookkeep.ui.mi.setting.SettingViewModel;
import com.luzh.bookkeep.ui.mi.user.UserCenterViewModel;
import com.luzh.bookkeep.ui.register.RegisterViewModel;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

/**
 * Created by goldze on 2019/3/26.
 */
public class AppViewModelFactory extends ViewModelProvider.NewInstanceFactory {
    @SuppressLint("StaticFieldLeak")
    private static volatile AppViewModelFactory INSTANCE;
    private final Application mApplication;
    private final DemoRepository mRepository;

    public static AppViewModelFactory getInstance(Application application) {
        if (INSTANCE == null) {
            synchronized (AppViewModelFactory.class) {
                if (INSTANCE == null) {
                    INSTANCE = new AppViewModelFactory(application, Injection.provideDemoRepository());
                }
            }
        }
        return INSTANCE;
    }

    @VisibleForTesting
    public static void destroyInstance() {
        INSTANCE = null;
    }

    private AppViewModelFactory(Application application, DemoRepository repository) {
        this.mApplication = application;
        this.mRepository = repository;
    }

    @NonNull
    @Override
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        if (modelClass.isAssignableFrom(MainViewModel.class)) {
            return (T) new MainViewModel(mApplication, mRepository);
        } else if (modelClass.isAssignableFrom(LoginViewModel.class)) {
            return (T) new LoginViewModel(mApplication, mRepository);
        } else if(modelClass.isAssignableFrom(AccountFragmentViewModel.class)){
            return (T) new AccountFragmentViewModel(mApplication, mRepository);
        } else if (modelClass.isAssignableFrom(MiFragmentViewModel.class)) {
            return (T) new MiFragmentViewModel(mApplication, mRepository);
        } else if (modelClass.isAssignableFrom(BillReportFragmentViewModel.class)) {
            return (T) new BillReportFragmentViewModel(mApplication, mRepository);
        } else if (modelClass.isAssignableFrom(BillListFragmentViewModel.class)) {
            return (T) new BillListFragmentViewModel(mApplication, mRepository);
        } else if (modelClass.isAssignableFrom(RegisterViewModel.class)) {
            return (T) new RegisterViewModel(mApplication, mRepository);
        } else if (modelClass.isAssignableFrom(ClassManagentViewModel.class)){
            return (T) new ClassManagentViewModel(mApplication, mRepository);
        } else if (modelClass.isAssignableFrom(BillAddViewModel.class)) {
            return (T) new BillAddViewModel(mApplication, mRepository);
        } else if (modelClass.isAssignableFrom(AccountEditViewModel.class)) {
            return (T) new AccountEditViewModel(mApplication, mRepository);
        } else if (modelClass.isAssignableFrom(CategoryEditViewModel.class)) {
            return (T) new CategoryEditViewModel(mApplication, mRepository);
        } else if (modelClass.isAssignableFrom(TransactionViewModel.class)) {
            return (T) new TransactionViewModel(mApplication, mRepository);
        } else if (modelClass.isAssignableFrom(BillEditViewModel.class)) {
            return (T) new BillEditViewModel(mApplication, mRepository);
        } else if (modelClass.isAssignableFrom(NotificationViewModel.class)) {
            return (T) new NotificationViewModel(mApplication, mRepository);
        } else if (modelClass.isAssignableFrom(BudgetViewModel.class)) {
            return (T) new BudgetViewModel(mApplication, mRepository);
        } else if (modelClass.isAssignableFrom(ReminderViewModel.class)) {
            return (T) new ReminderViewModel(mApplication, mRepository);
        } else if (modelClass.isAssignableFrom(SettingViewModel.class)) {
            return (T) new SettingViewModel(mApplication, mRepository);
        } else if (modelClass.isAssignableFrom(UserCenterViewModel.class)) {
            return (T) new UserCenterViewModel(mApplication, mRepository);
        }

        throw new IllegalArgumentException("Unknown ViewModel class: " + modelClass.getName());
    }
}
