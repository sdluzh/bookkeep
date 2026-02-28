package com.luzh.bookkeep.ui.addaccount.adapter;


import android.view.ViewGroup;

import androidx.databinding.ViewDataBinding;


import com.luzh.bookkeep.databinding.AddBillItemViewpagerBinding;

import me.tatarka.bindingcollectionadapter2.BindingViewPagerAdapter;

public class AccountAddAdapter extends BindingViewPagerAdapter<AccountAddItemViewModel> {


    @Override
    public void onBindBinding(final ViewDataBinding binding, int variableId, int layoutRes, final int position, AccountAddItemViewModel item) {
        super.onBindBinding(binding, variableId, layoutRes, position, item);
        //这里可以强转成ViewPagerItemViewModel对应的ViewDataBinding，
        AddBillItemViewpagerBinding _binding = (AddBillItemViewpagerBinding) binding;
    }

    @Override
    public void destroyItem(ViewGroup container, int position, Object object) {
        super.destroyItem(container, position, object);
    }
}
