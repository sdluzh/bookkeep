package com.luzh.bookkeep.ui.main.fragment;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;


import com.luzh.bookkeep.data.DemoRepository;
import com.luzh.bookkeep.data.db.BillRepository;
import com.luzh.bookkeep.entity.UserEntity;
import com.luzh.bookkeep.ui.login.LoginActivity;
import com.luzh.bookkeep.ui.mi.budget.BudgetActivity;
import com.luzh.bookkeep.ui.mi.classmamagent.ClassManagementActivity;
import com.luzh.bookkeep.ui.mi.notification.NotificationActivity;
import com.luzh.bookkeep.ui.mi.reminder.ReminderActivity;
import com.luzh.bookkeep.ui.mi.setting.SettingActivity;
import com.luzh.bookkeep.ui.mi.user.UserCenterActivity;
import com.lxj.xpopup.XPopup;

import me.luzh.mvvmhabit.base.BaseViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;
import me.luzh.mvvmhabit.utils.StringUtils;
import me.luzh.mvvmhabit.utils.ToastUtils;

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
    Context mContext;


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
        try {
            String size = calculateCacheSize();
            cacheSize.set(size);
        } catch (Exception e) {
            cacheSize.set("0.00MB");
        }
    }
    
    private String calculateCacheSize() {
        android.os.StatFs statFs = new android.os.StatFs(getApplication().getCacheDir().getPath());
        long blockSize = statFs.getBlockSizeLong();
        long totalBlocks = statFs.getBlockCountLong();
        long availableBlocks = statFs.getAvailableBlocksLong();
        
        long usedBlocks = totalBlocks - availableBlocks;
        long usedBytes = usedBlocks * blockSize;
        
        double mb = usedBytes / (1024.0 * 1024.0);
        return String.format("%.2fMB", mb);
    }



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
             startActivity(NotificationActivity.class);
        }
    });

    // 预算设置点击事件
    public BindingCommand budgetOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            // TODO: 跳转到预算设置页面
             startActivity(BudgetActivity.class);
        }
    });

    // 提醒设置点击事件
    public BindingCommand reminderOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            // TODO: 跳转到提醒设置页面
             startActivity(ReminderActivity.class);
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
             startActivity(SettingActivity.class);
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
            new XPopup.Builder(mContext)
                    .dismissOnBackPressed(false)
                    .dismissOnTouchOutside(false)
                    .asConfirm("关于我们", "版本：1.0.0\n开发者：luzh\n一款简洁实用的记账本应用",
                            "返回", "我知道了", () -> {
                            }, () -> {
                            }, true).show();

        }
    });

    // 意见反馈点击事件
    public BindingCommand feedbackOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            new XPopup.Builder(mContext)
                    .dismissOnBackPressed(false)
                    .dismissOnTouchOutside(false)
                    .asConfirm("意见反馈", "请发送邮件至：sdluzh@163.com",
                            "返回", "我知道了", () -> {
                            }, () -> {
                            }, true).show();
            // TODO: 跳转到意见反馈页面
            // startActivity(FeedbackActivity.class);
        }
    });

    // 隐私政策点击事件
    public BindingCommand privacyOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            new XPopup.Builder(mContext)
                    .dismissOnBackPressed(false)
                    .dismissOnTouchOutside(false)
                    .asConfirm("隐私政策", "我们重视您的隐私保护...\n（内容待完善）",
                            "返回", "我知道了", () -> {
                            }, () -> {
                            }, true).show();
            // TODO: 跳转到隐私政策页面或显示 WebView
            // startActivity(PrivacyPolicyActivity.class);
        }
    });

    // 用户协议点击事件
    public BindingCommand agreementOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            new XPopup.Builder(mContext)
                    .dismissOnBackPressed(false)
                    .dismissOnTouchOutside(false)
                    .asConfirm("用户协议", "欢迎使用记账本应用...\n（内容待完善）",
                            "返回", "我知道了", () -> {
                            }, () -> {
                            }, true).show();
            // TODO: 跳转到用户协议页面或显示 WebView
            // startActivity(UserAgreementActivity.class);
        }
    });

    // 编辑用户信息点击事件
    public BindingCommand editUserOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
             startActivity(UserCenterActivity.class);
        }
    });

    // 检查更新逻辑
    private void checkUpdate() {
        // TODO: 实现检查更新的逻辑
        ToastUtils.showShort("当前为最新版本！");
    }

    // 清除缓存逻辑
    private void clearCache() {
        // TODO: 实现清除缓存的逻辑
        new XPopup.Builder(mContext)
                .dismissOnBackPressed(false)
                .dismissOnTouchOutside(false)
                .asConfirm("清除缓存", "确认要清楚缓存吗？",
                        "返回", "清理", () -> {
                            loadCacheSize();
                            dismissDialog();
                            ToastUtils.showShort("缓存已清理！");
                        }, () -> {
                        }, true).show();

    }

    public void initContext(Context context){
        mContext=context;
    }


}
