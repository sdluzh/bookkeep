package com.luzh.bookkeep.ui.main.fragment;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.Nullable;


import com.google.android.material.tabs.TabLayout;
import com.luzh.bookkeep.BR;
import com.luzh.bookkeep.R;
import com.luzh.bookkeep.databinding.FragmentBillListBinding;

import me.luzh.mvvmhabit.base.BaseFragment;

/**
 * Created by goldze on 2018/7/18.
 */

public class BillListFragment extends BaseFragment<FragmentBillListBinding,BillListFragmentViewModel> {
    @Override
    public int initContentView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return R.layout.fragment_bill_list;
    }

    @Override
    public int initVariableId() {
        return BR.viewModel;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public void initData() {
        super.initData();
        viewModel.initContext(getActivity());
        viewModel.getDate(true,viewModel.dateInt);
        initTabLayout();
        viewModel.initDB();
    }

    @Override
    public void onStart() {
        super.onStart();
//        viewModel.databaseClass();
    }


    /**
     * 初始化TabLayout
     */
    private void initTabLayout() {
        binding.tabFilter.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                int position = tab.getPosition();
                Log.d("TAG", "onTabSelected: " + position);
                switch (position) {
                    case 0:
//                        viewModel.getAllBills();
                        break;
                    case 1:
//                        viewModel.getTodayBills();
                        break;
                    case 2:
//                        viewModel.getWeekBills();
                        break;
                    case 3:
//                        viewModel.getMonthBills();
                        break;
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
                // 重新加载当前Tab的数据
                onTabSelected(tab);
            }
        });
    }


}
