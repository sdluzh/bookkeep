package com.luzh.bookkeep.ui.main.fragment;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableList;

import com.luzh.bookkeep.BR;
import com.luzh.bookkeep.R;
import com.luzh.bookkeep.data.DemoRepository;
import com.luzh.bookkeep.ui.main.adapter.BillListRecycleItemViewModel;

import me.luzh.mvvmhabit.base.BaseViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;
import me.tatarka.bindingcollectionadapter2.ItemBinding;
import me.tatarka.bindingcollectionadapter2.OnItemBind;

public class AccountFragmentViewModel extends BaseViewModel<DemoRepository> {







    //给RecyclerView添加ObservableList
    public ObservableList<BillListRecycleItemViewModel> observableList = new ObservableArrayList<>();
    //RecyclerView多布局添加ItemBinding
    public ItemBinding<BillListRecycleItemViewModel> itemBinding = ItemBinding.of(new OnItemBind<BillListRecycleItemViewModel>() {
        @Override
        public void onItemBind(@NonNull ItemBinding itemBinding, int position, BillListRecycleItemViewModel item) {
            itemBinding.set(BR.viewModel, R.layout.item_bill_list);
        }
    });
    public AccountFragmentViewModel(@NonNull Application application) {
        super(application);
    }

    public AccountFragmentViewModel(@NonNull Application application, DemoRepository model) {
        super(application, model);
    }

    public BindingCommand gobackCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {

        }
    });


}
