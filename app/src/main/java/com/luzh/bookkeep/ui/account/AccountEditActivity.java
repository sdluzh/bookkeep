package com.luzh.bookkeep.ui.account;

import android.content.pm.ActivityInfo;
import android.os.Bundle;

import androidx.lifecycle.ViewModelProviders;

import com.luzh.bookkeep.BR;
import com.luzh.bookkeep.R;
import com.luzh.bookkeep.app.AppApplication;
import com.luzh.bookkeep.app.AppViewModelFactory;
import com.luzh.bookkeep.databinding.ActivityAccountEditBinding;
import com.luzh.bookkeep.entity.AccountEntity;

import me.luzh.mvvmhabit.base.BaseActivity;

public class AccountEditActivity extends BaseActivity<ActivityAccountEditBinding, AccountEditViewModel> {


    public static final String EXTRA_ACCOUNT_ENTITY = "extra_account_entity";


    @Override
    public int initContentView(Bundle savedInstanceState) {
        return R.layout.activity_account_edit;
    }

    @Override
    public int initVariableId() {
        return BR.viewModel;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // 强制竖屏
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        viewModel.initContext( this);
    }

    @Override
    public AccountEditViewModel initViewModel() {
        //使用自定义的ViewModelFactory来创建ViewModel
        AppViewModelFactory factory = AppViewModelFactory.getInstance(AppApplication.getInstance());
        return ViewModelProviders.of(this, factory).get(AccountEditViewModel.class);
    }


    @Override
    public void initViewObservable() {
        super.initViewObservable();

        viewModel.uc.shotEvent.observe(this, v -> {


        });
    }

    @Override
    public void initData() {
        super.initData();
        // 检查是否是编辑模式
        AccountEntity accountEntity = (AccountEntity) getIntent().getSerializableExtra(EXTRA_ACCOUNT_ENTITY);
        if (accountEntity != null) {
            viewModel.initEditModel(accountEntity);
        }
    }
}