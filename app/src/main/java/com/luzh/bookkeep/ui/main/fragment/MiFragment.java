package com.luzh.bookkeep.ui.main.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;

import com.luzh.bookkeep.BR;
import com.luzh.bookkeep.R;
import com.luzh.bookkeep.app.AppApplication;
import com.luzh.bookkeep.app.AppViewModelFactory;
import com.luzh.bookkeep.databinding.FragmentMiBinding;

import me.luzh.mvvmhabit.base.BaseFragment;

/**
 * Created by goldze on 2018/7/18.
 */

public class MiFragment extends BaseFragment<FragmentMiBinding, MiFragmentViewModel> {
    @Override
    public int initContentView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return R.layout.fragment_mi;
    }

    @Override
    public int initVariableId() {
        return BR.viewModel;
    }

    @Override
    public MiFragmentViewModel initViewModel() {
        //使用自定义的ViewModelFactory来创建ViewModel
        AppViewModelFactory factory = AppViewModelFactory.getInstance(AppApplication.getInstance());
        return ViewModelProviders.of(this, factory).get(MiFragmentViewModel.class);
//        return super.initViewModel();
    }

    @Override
    public void initData() {
        super.initData();
        viewModel.loadUserInfo();
        viewModel.loadCacheSize();
        viewModel.initContext(getContext());
    }
}
