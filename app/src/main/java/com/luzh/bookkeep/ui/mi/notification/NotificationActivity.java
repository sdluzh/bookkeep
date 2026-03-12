package com.luzh.bookkeep.ui.mi.notification;

import android.content.pm.ActivityInfo;
import android.os.Bundle;

import androidx.lifecycle.ViewModelProviders;

import com.google.android.material.tabs.TabLayout;
import com.luzh.bookkeep.BR;
import com.luzh.bookkeep.R;
import com.luzh.bookkeep.app.AppViewModelFactory;
import com.luzh.bookkeep.databinding.ActivityClassMangmentBinding;
import com.luzh.bookkeep.databinding.ActivityNotificationBinding;
import com.luzh.bookkeep.entity.BillClassTypeEntity;

import me.luzh.mvvmhabit.base.BaseActivity;

public class NotificationActivity extends BaseActivity<ActivityNotificationBinding, NotificationViewModel> {
    @Override
    public void initParam() {
        super.initParam();
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
    }

    @Override
    public int initContentView(Bundle savedInstanceState) {
        return R.layout.activity_notification;
    }

    @Override
    public int initVariableId() {
        return BR.viewModel;
    }


    @Override
    public NotificationViewModel initViewModel() {
        AppViewModelFactory factory = AppViewModelFactory.getInstance(getApplication());
        return ViewModelProviders.of(this, factory).get(NotificationViewModel.class);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        viewModel.initData();
    }


}
