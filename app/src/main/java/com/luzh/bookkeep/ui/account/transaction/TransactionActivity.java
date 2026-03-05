package com.luzh.bookkeep.ui.account.transaction;

import android.content.pm.ActivityInfo;
import android.os.Bundle;

import androidx.lifecycle.ViewModelProviders;

import com.luzh.bookkeep.BR;
import com.luzh.bookkeep.R;
import com.luzh.bookkeep.app.AppApplication;
import com.luzh.bookkeep.app.AppViewModelFactory;
import com.luzh.bookkeep.databinding.ActivityAccountTransactionBinding;

import me.luzh.mvvmhabit.base.BaseActivity;

public class TransactionActivity extends BaseActivity<ActivityAccountTransactionBinding, TransactionViewModel> {


    public static final String EXTRA_ACCOUNT_ENTITY = "extra_account_entity";


    @Override
    public int initContentView(Bundle savedInstanceState) {
        return R.layout.activity_account_transaction;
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
    public TransactionViewModel initViewModel() {
        //使用自定义的ViewModelFactory来创建ViewModel
        AppViewModelFactory factory = AppViewModelFactory.getInstance(AppApplication.getInstance());
        return ViewModelProviders.of(this, factory).get(TransactionViewModel.class);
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
        viewModel.loadAccountTransactions();

    }
}