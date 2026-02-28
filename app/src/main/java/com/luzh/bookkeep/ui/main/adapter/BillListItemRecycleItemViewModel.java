package com.luzh.bookkeep.ui.main.adapter;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;

import com.luzh.bookkeep.ui.main.fragment.BillListFragmentViewModel;

import me.luzh.mvvmhabit.base.MultiItemViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;
import me.luzh.mvvmhabit.utils.ToastUtils;


/**
 * Create Author：goldze
 * Create Date：2019/01/25
 * Description：
 */

public class BillListItemRecycleItemViewModel extends MultiItemViewModel<BillListFragmentViewModel> {
//    public ObservableField<BillListEntity.BillListBean> billListBean = new ObservableField<>();
    public ObservableField<String> billMoney = new ObservableField<>("");

    public ObservableField<String> distance = new ObservableField<>("");
    public ObservableField<String> imgBillPhotoUrl = new ObservableField<>("");


    public BillListItemRecycleItemViewModel(@NonNull BillListFragmentViewModel viewModel) {
        super(viewModel);

    }

    //条目的点击事件
    public BindingCommand itemClick = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            ToastUtils.showShort("我是lb布局");

        }
    });

    public BindingCommand imgOnClick = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            ToastUtils.showShort("我是tu");

        }
    });

}
