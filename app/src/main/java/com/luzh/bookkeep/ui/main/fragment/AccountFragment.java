package com.luzh.bookkeep.ui.main.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.Nullable;


import com.luzh.bookkeep.BR;
import com.luzh.bookkeep.R;
import com.luzh.bookkeep.databinding.FragmentAccountBinding;

import me.luzh.mvvmhabit.base.BaseFragment;

/**
 * Created by goldze on 2018/7/18.
 */

public class AccountFragment extends BaseFragment<FragmentAccountBinding, AccountFragmentViewModel>{
    @Override
    public int initContentView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return R.layout.fragment_account;
    }

    @Override
    public int initVariableId() {
        return BR.viewModel;
    }

    @Override
    public void initData() {
        super.initData();
        viewModel.initContext(getActivity());
        viewModel.initData();

        // 设置下拉刷新
        binding.swipeRefreshLayout.setOnRefreshListener(() -> {
            viewModel.loadAllAccounts();
            binding.swipeRefreshLayout.setRefreshing(false);
        });


    }

}
