package com.luzh.bookkeep.ui.editbill;

import android.content.pm.ActivityInfo;
import android.os.Bundle;

import androidx.lifecycle.ViewModelProviders;

import com.luzh.bookkeep.BR;
import com.luzh.bookkeep.R;
import com.luzh.bookkeep.app.AppApplication;
import com.luzh.bookkeep.app.AppViewModelFactory;
import com.luzh.bookkeep.databinding.ActivityBillEditBinding;
import com.luzh.bookkeep.entity.BillListEntity;
import com.luzh.bookkeep.ui.addbill.BillAddActivity;

import me.luzh.mvvmhabit.base.BaseActivity;

public class BillEditActivity extends BaseActivity<ActivityBillEditBinding, BillEditViewModel> {

    public static final String EXTRA_BILL_ENTITY = "extra_bill_entity";

    @Override
    public int initContentView(Bundle savedInstanceState) {
        return R.layout.activity_bill_edit;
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
        viewModel.initContext(this);
    }

    @Override
    public BillEditViewModel initViewModel() {
        AppViewModelFactory factory = AppViewModelFactory.getInstance(AppApplication.getInstance());
        return ViewModelProviders.of(this, factory).get(BillEditViewModel.class);
    }

    @Override
    public void initData() {
        super.initData();

        // 获取传递的账单数据
        BillListEntity billEntity = (BillListEntity) getIntent().getSerializableExtra(EXTRA_BILL_ENTITY);
        if (billEntity != null) {
            viewModel.initEditData(billEntity);
        } else {
            finish();
        }
    }
}
