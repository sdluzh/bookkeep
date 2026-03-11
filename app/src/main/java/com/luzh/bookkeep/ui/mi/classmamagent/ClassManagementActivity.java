package com.luzh.bookkeep.ui.mi.classmamagent;

import android.content.pm.ActivityInfo;
import android.os.Bundle;


import androidx.lifecycle.ViewModelProviders;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.google.android.material.tabs.TabLayout;
import com.luzh.bookkeep.BR;
import com.luzh.bookkeep.R;
import com.luzh.bookkeep.app.AppViewModelFactory;
import com.luzh.bookkeep.databinding.ActivityClassMangmentBinding;
import com.luzh.bookkeep.entity.BillClassTypeEntity;
import com.luzh.bookkeep.ui.login.LoginViewModel;

import me.luzh.mvvmhabit.base.BaseActivity;

/**
 * Created by goldze on 2017/7/17.
 */

public class ClassManagementActivity extends BaseActivity<ActivityClassMangmentBinding, ClassManagentViewModel> {
    @Override
    public void initParam() {
        super.initParam();
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
    }

    @Override
    public int initContentView(Bundle savedInstanceState) {
        return R.layout.activity_class_mangment;
    }

    @Override
    public int initVariableId() {
        return BR.viewModel;
    }


    @Override
    public ClassManagentViewModel initViewModel() {
        //使用自定义的 ViewModelFactory 来创建 ViewModel，如果不重写该方法，则默认会调用 LoginViewModel(@NonNull Application application) 构造方法
        AppViewModelFactory factory = AppViewModelFactory.getInstance(getApplication());
        return ViewModelProviders.of(this, factory).get(ClassManagentViewModel.class);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

//        viewModel.init();
        initView();
        viewModel.onTypeChange(BillClassTypeEntity.TYPE_EXPENSE);
        observeViewModel();
    }

    private void initView() {
        TabLayout tabLayout =binding.classTabs;
        final TabLayout.Tab tabExpense = tabLayout.newTab();
        final TabLayout.Tab tabIncome = tabLayout.newTab();
        tabExpense.setText("支出");
        tabIncome.setText("收入");
        tabLayout.addTab(tabExpense);
        tabLayout.addTab(tabIncome);
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {

            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                if (tab == tabExpense) {
                    viewModel.onTypeChange(BillClassTypeEntity.TYPE_EXPENSE);
                }
                if (tab == tabIncome) {
                    viewModel.onTypeChange(BillClassTypeEntity.TYPE_INCOME);
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {

            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }
        });

        setupSwipeRefreshLayout();
    }

    private void setupSwipeRefreshLayout() {
        SwipeRefreshLayout swipeRefreshLayout = binding.swipeRefresh;
        swipeRefreshLayout.setColorSchemeResources(
            R.color.colorPrimary,
            R.color.colorPrimaryDark,
            R.color.colorAccent
        );
        
        swipeRefreshLayout.setOnRefreshListener(() -> {
            viewModel.onTypeChange(viewModel.mType);
        });
    }

    private void observeViewModel() {
        viewModel.uc.refreshing.observe(this, v -> {
            if (v) {
                binding.swipeRefresh.setRefreshing(false);
            }

        });
    }
}
