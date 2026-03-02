package com.luzh.bookkeep.ui.main.adapter;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;

import com.luzh.bookkeep.BR;
import com.luzh.bookkeep.R;
import com.luzh.bookkeep.entity.BillListEntity;
import com.luzh.bookkeep.ui.main.fragment.BillListFragmentViewModel;

import me.luzh.mvvmhabit.base.MultiItemViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;
import me.luzh.mvvmhabit.utils.ToastUtils;
import me.tatarka.bindingcollectionadapter2.ItemBinding;
import me.tatarka.bindingcollectionadapter2.OnItemBind;

/**
 * Create Author：goldze
 * Create Date：2019/01/25
 * Description：
 */

public class BillListRecycleItemViewModel extends MultiItemViewModel<BillListFragmentViewModel> {
    public BillListEntity billListEntity = new BillListEntity();
    // 添加每日收支统计字段
    public ObservableField<String> dayIncome = new ObservableField<>("0.00");
    public ObservableField<String> dayExpense = new ObservableField<>("0.00");


    public ObservableList<BillListItemRecycleItemViewModel> observableList = new ObservableArrayList<>();
    //RecyclerView多布局添加ItemBinding
    public ItemBinding<BillListItemRecycleItemViewModel> itemBinding = ItemBinding.of(new OnItemBind<BillListItemRecycleItemViewModel>() {

        @Override
        public void onItemBind(@NonNull ItemBinding itemBinding, int position, BillListItemRecycleItemViewModel item) {
            itemBinding.set(BR.viewModel, R.layout.item_bill_list_item);
        }
    });


    public BillListRecycleItemViewModel(@NonNull BillListFragmentViewModel viewModel,BillListEntity billListEntity) {
        super(viewModel);
        this.billListEntity = billListEntity;

        
//        observableList.clear();
//        for (BillListEntity.BillListBean bean : billListEntity.getBillList()) {
//            observableList.add(new BillListItemRecycleItemViewModel(viewModel,bean));
//
//        }

    }

    //条目的点击事件
    public BindingCommand itemClick = new BindingCommand(new BindingAction() {
        @Override
        public void call() {

            ToastUtils.showShort("点击了日期: " + billListEntity.billTime);
        }
    });
}
