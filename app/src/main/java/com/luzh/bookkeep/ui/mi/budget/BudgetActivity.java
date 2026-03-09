package com.luzh.bookkeep.ui.mi.budget;

import android.content.pm.ActivityInfo;
import android.os.Bundle;

import androidx.lifecycle.ViewModelProviders;

import com.luzh.bookkeep.BR;
import com.luzh.bookkeep.R;
import com.luzh.bookkeep.app.AppViewModelFactory;
import com.luzh.bookkeep.databinding.ActivityBudgetBinding;

import me.luzh.mvvmhabit.base.BaseActivity;

/**
 * Created by goldze on 2017/7/17.
 */

public class BudgetActivity extends BaseActivity<ActivityBudgetBinding, BudgetViewModel> {
    @Override
    public void initParam() {
        super.initParam();
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
    }

    @Override
    public int initContentView(Bundle savedInstanceState) {
        return R.layout.activity_budget;
    }

    @Override
    public int initVariableId() {
        return BR.viewModel;
    }


    @Override
    public BudgetViewModel initViewModel() {
        //使用自定义的ViewModelFactory来创建ViewModel，如果不重写该方法，则默认会调用LoginViewModel(@NonNull Application application)构造方法
        AppViewModelFactory factory = AppViewModelFactory.getInstance(getApplication());
        return ViewModelProviders.of(this, factory).get(BudgetViewModel.class);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        initView();
    }

    private void initView() {


    }
}
