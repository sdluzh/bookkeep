package com.luzh.bookkeep.ui.mi.user;

import android.content.pm.ActivityInfo;
import android.os.Bundle;

import androidx.lifecycle.ViewModelProviders;

import com.luzh.bookkeep.BR;
import com.luzh.bookkeep.R;
import com.luzh.bookkeep.app.AppViewModelFactory;
import com.luzh.bookkeep.databinding.ActivityUserCenterBinding;

import me.luzh.mvvmhabit.base.BaseActivity;

public class UserCenterActivity extends BaseActivity<ActivityUserCenterBinding, UserCenterViewModel> {
    @Override
    public void initParam() {
        super.initParam();
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
    }

    @Override
    public int initContentView(Bundle savedInstanceState) {
        return R.layout.activity_user_center;
    }

    @Override
    public int initVariableId() {
        return BR.viewModel;
    }


    @Override
    public UserCenterViewModel initViewModel() {
        AppViewModelFactory factory = AppViewModelFactory.getInstance(getApplication());
        return ViewModelProviders.of(this, factory).get(UserCenterViewModel.class);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        initView();
    }

    private void initView() {


    }
}
