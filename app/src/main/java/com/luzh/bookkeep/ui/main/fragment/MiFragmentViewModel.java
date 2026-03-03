package com.luzh.bookkeep.ui.main.fragment;

import android.app.Application;
import android.text.TextUtils;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;


import com.luzh.bookkeep.data.DemoRepository;
import com.luzh.bookkeep.data.db.BillRepository;
import com.luzh.bookkeep.entity.UserEntity;
import com.luzh.bookkeep.ui.login.LoginActivity;
import com.luzh.bookkeep.ui.mi.classmamagent.ClassManagementActivity;

import me.luzh.mvvmhabit.base.BaseViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;
import me.luzh.mvvmhabit.utils.StringUtils;

public class MiFragmentViewModel extends BaseViewModel<DemoRepository> {

    // 用户信息 observable
    public ObservableField<String> userName = new ObservableField<>("未登录");
    public ObservableField<String> userAvatar = new ObservableField<>("");
    public ObservableField<String> version = new ObservableField<>("版本 1.0.0");
    public ObservableField<String> cacheSize = new ObservableField<>("0.00MB");

    // 用户设置 observable
    public ObservableField<Boolean> notificationEnabled = new ObservableField<>(false);
    public ObservableField<Boolean> reminderEnabled = new ObservableField<>(false);
    public ObservableField<String> budgetLimit = new ObservableField<>("0.00");

    public BillRepository billRepository;


    public MiFragmentViewModel(@NonNull Application application) {
        super(application);
    }

    public MiFragmentViewModel(@NonNull Application application, DemoRepository model) {
        super(application, model);
        billRepository = new BillRepository(application);
    }

    // 加载用户信息
    public void loadUserInfo() {
        String token = model.getToken();
        Log.e("token",token);
        if (!StringUtils.isEmpty(token)) {
            // 已登录，从本地数据库加载用户信息
            // TODO: 从数据库加载实际的用户信息
            UserEntity user = billRepository.getUserByToken(token);
            Log.v("user",user.toString());
            userName.set(user.getUserId());
        } else {
            userName.set("未登录");
        }
    }

    // 加载缓存大小
    public void loadCacheSize() {
        // TODO: 计算实际缓存大小
        cacheSize.set("1.00MB");
    }

    public BindingCommand gobackCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            model.saveToken("");
            startActivity(LoginActivity.class);
            finish();
        }
    });

    //跳转到分类管理
    public BindingCommand categoryOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            startActivity(ClassManagementActivity.class);
        }
    });

    // 通知设置点击事件
    public BindingCommand notificationOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            // TODO: 跳转到通知设置页面
            // startActivity(NotificationSettingsActivity.class);
        }
    });

    // 预算设置点击事件
    public BindingCommand budgetOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            // TODO: 跳转到预算设置页面
            // startActivity(BudgetSettingsActivity.class);
        }
    });

    // 提醒设置点击事件
    public BindingCommand reminderOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            // TODO: 跳转到提醒设置页面
            // startActivity(ReminderSettingsActivity.class);
        }
    });

    // 数据导出点击事件
    public BindingCommand exportOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            // TODO: 跳转到数据导出页面或执行导出操作
            // startActivity(DataExportActivity.class);
        }
    });

    // 数据导入点击事件
    public BindingCommand importOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            // TODO: 跳转到数据导入页面或执行导入操作
            // startActivity(DataImportActivity.class);
        }
    });

    // 系统设置点击事件
    public BindingCommand systemOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            // TODO: 跳转到系统设置页面
            // startActivity(SystemSettingsActivity.class);
        }
    });

    // 检查更新点击事件
    public BindingCommand updateOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            // TODO: 执行检查更新逻辑
            checkUpdate();
        }
    });

    // 清除缓存点击事件
    public BindingCommand clearCacheOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            // TODO: 执行清除缓存逻辑
            clearCache();
        }
    });

    // 关于我们点击事件
    public BindingCommand aboutOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            // TODO: 跳转到关于我们页面
            // startActivity(AboutActivity.class);
        }
    });

    // 意见反馈点击事件
    public BindingCommand feedbackOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            // TODO: 跳转到意见反馈页面
            // startActivity(FeedbackActivity.class);
        }
    });

    // 隐私政策点击事件
    public BindingCommand privacyOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            // TODO: 跳转到隐私政策页面或显示 WebView
            // startActivity(PrivacyPolicyActivity.class);
        }
    });

    // 用户协议点击事件
    public BindingCommand agreementOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            // TODO: 跳转到用户协议页面或显示 WebView
            // startActivity(UserAgreementActivity.class);
        }
    });

    // 编辑用户信息点击事件
    public BindingCommand editUserOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            // TODO: 跳转到编辑用户信息页面
            // startActivity(EditUserInfoActivity.class);
        }
    });

    // 检查更新逻辑
    private void checkUpdate() {
        // TODO: 实现检查更新的逻辑
        showDialog("正在检查更新...");
        dismissDialog();
    }

    // 清除缓存逻辑
    private void clearCache() {
        // TODO: 实现清除缓存的逻辑
        showDialog("正在清除缓存...");
        loadCacheSize();
        dismissDialog();
    }


}
