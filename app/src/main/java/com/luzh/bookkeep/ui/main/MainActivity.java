package com.luzh.bookkeep.ui.main;


import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.view.View;

import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;

import com.google.android.material.snackbar.Snackbar;
import com.luzh.bookkeep.BR;
import com.luzh.bookkeep.R;
import com.luzh.bookkeep.app.AppViewModelFactory;
import com.luzh.bookkeep.databinding.ActivityMainBinding;
import com.luzh.bookkeep.ui.main.fragment.BillListFragment;
import com.luzh.bookkeep.ui.main.fragment.BillReportFragment;
import com.luzh.bookkeep.ui.main.fragment.MiFragment;
import com.luzh.bookkeep.ui.main.fragment.AccountFragment;
import com.luzh.bookkeep.ui.register.RegisterViewModel;


import java.util.ArrayList;
import java.util.List;

import me.luzh.mvvmhabit.base.BaseActivity;
import me.luzh.mvvmhabit.utils.ToastUtils;
import me.majiajie.pagerbottomtabstrip.NavigationController;
import me.majiajie.pagerbottomtabstrip.listener.OnTabItemSelectedListener;

public class MainActivity extends BaseActivity<ActivityMainBinding, MainViewModel> {

    private List<Fragment> mFragments;

    @Override
    public int initContentView(Bundle savedInstanceState) {
        return R.layout.activity_main;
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
    }

    @Override
    public MainViewModel initViewModel() {
        return super.initViewModel();
    }



    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {
        super.onPointerCaptureChanged(hasCapture);
    }

    @Override
    public void initData() {
        super.initData();
        initFragment();
        initBottomTab();
//        initFloating();
    }

    private void initFloating() {
//        //悬浮
//        binding.add.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG)
//                        .setAction("Action", null).show();
//
//                ToastUtils.showShort("功能开发中add");
//
//            }
//        });
    }


    private void initFragment() {
        mFragments = new ArrayList<>();
        mFragments.add(new BillListFragment());
        mFragments.add(new BillReportFragment());
        mFragments.add(new AccountFragment());
        mFragments.add(new MiFragment());
        //默认选中第一个
        commitAllowingStateLoss(0);
    }

    private void initBottomTab() {
        NavigationController navigationController = binding.pagerBottomTab.material()
                .addItem(R.mipmap.icon_main_record, "账单")
                .addItem(R.mipmap.icon_main_trend, "图表")
//                .addItem(R.mipmap.action_add, "")
                .addItem(R.mipmap.icon_main_find, "资产")
                .addItem(R.mipmap.icon_main_mine, "我的")
                .setDefaultColor(ContextCompat.getColor(this, R.color.textColorVice))
                .build();
        //底部按钮的点击事件监听
        navigationController.addTabItemSelectedListener(new OnTabItemSelectedListener() {
            @Override
            public void onSelected(int index, int old) {
//                FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
//                transaction.replace(R.id.frameLayout, mFragments.get(index));
//                transaction.commitAllowingStateLoss();
                commitAllowingStateLoss(index);
//                switch ( index){
//
//
//                    case 0:
//                    case 1:
//                        break;
//                    case 3:
//                    case 2:
//                        commitAllowingStateLoss(index);
//                        break;
////                    case 4:
////                        ToastUtils.showShort("功能开发中");
////                        break;
//
//
//                }
            }

            @Override
            public void onRepeat(int index) {
            }
        });
    }
    private void commitAllowingStateLoss(int position) {
        hideAllFragment();
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        Fragment currentFragment = getSupportFragmentManager().findFragmentByTag(position + "");
        if (currentFragment != null) {
            transaction.show(currentFragment);
        } else {
            currentFragment = mFragments.get(position);
            transaction.add(R.id.frameLayout, currentFragment, position + "");
        }
        transaction.commitAllowingStateLoss();
    }

    //隐藏所有Fragment
    private void hideAllFragment() {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        for (int i = 0; i < mFragments.size(); i++) {
            Fragment currentFragment = getSupportFragmentManager().findFragmentByTag(i + "");
            if (currentFragment != null) {
                transaction.hide(currentFragment);
            }
        }
        transaction.commitAllowingStateLoss();
    }
}
