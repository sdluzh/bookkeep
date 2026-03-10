package com.luzh.bookkeep.ui.mi.classmamagent.edit;

import android.content.pm.ActivityInfo;
import android.os.Bundle;

import androidx.lifecycle.ViewModelProviders;

import com.luzh.bookkeep.BR;
import com.luzh.bookkeep.R;
import com.luzh.bookkeep.app.AppViewModelFactory;
import com.luzh.bookkeep.databinding.ActivityCategoryEditBinding;
import com.luzh.bookkeep.entity.BillClassTypeEntity;

import me.luzh.mvvmhabit.base.BaseActivity;

public class CategoryEditActivity extends BaseActivity<ActivityCategoryEditBinding, CategoryEditViewModel> {

    public static final int OPERATION_ADD = 1;
    public static final int OPERATION_EDIT = 2;

    @Override
    public void initParam() {
        super.initParam();
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
    }

    @Override
    public int initContentView(Bundle savedInstanceState) {
        return R.layout.activity_category_edit;
    }

    @Override
    public int initVariableId() {
        return BR.viewModel;
    }

    @Override
    public CategoryEditViewModel initViewModel() {
        AppViewModelFactory factory = AppViewModelFactory.getInstance(getApplication());
        return ViewModelProviders.of(this, factory).get(CategoryEditViewModel.class);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            int operation = bundle.getInt("operation", OPERATION_ADD);
            int type = bundle.getInt("type", BillClassTypeEntity.TYPE_EXPENSE);
            
            if (operation == OPERATION_EDIT && bundle.containsKey("category")) {
                BillClassTypeEntity category = (BillClassTypeEntity) bundle.getSerializable("category");
                viewModel.setCategoryData(category);
            } else {
                viewModel.setOperationType(type);
            }
        }

        initView();
    }

    private void initView() {
        binding.setViewModel(viewModel);
    }
}
