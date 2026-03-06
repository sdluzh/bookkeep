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
        initSwipeRefresh();
    }

    @Override
    public void onStart() {
        super.onStart();
//        viewModel.databaseClass();
    }

    /**
     * 初始化下拉刷新
     */
    private void initSwipeRefresh() {
        binding.swipeRefresh.setColorSchemeResources(
                R.color.colorPrimary,
                R.color.colorAccent,
                R.color.colorPrimaryDark
        );
        
        binding.swipeRefresh.setOnRefreshListener(() -> {
            viewModel.refreshData();
            binding.swipeRefresh.setRefreshing(false);
        });
    }

    /**
     * 初始化 TabLayout
     */
    private void initTabLayout() {
        binding.tabFilter.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                int position = tab.getPosition();
                Log.d("TAG", "onTabSelected: " + position);
                switch (position) {
                    case 0:
                        // 全部
                        viewModel.loadBillsByFilter(0);
                        break;
                    case 1:
                        // 今日
                        viewModel.loadBillsByFilter(1);
                        break;
                    case 2:
                        // 本周
                        viewModel.loadBillsByFilter(2);
                        break;
                    case 3:
                        // 本月
                        viewModel.loadBillsByFilter(3);
                        break;
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
                // 重新加载当前 Tab 的数据
                onTabSelected(tab);
            }
        });
    }


}
