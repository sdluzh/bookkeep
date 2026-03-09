package com.luzh.bookkeep.ui.main.adapter;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;

import com.luzh.bookkeep.BR;
import com.luzh.bookkeep.R;
import com.luzh.bookkeep.entity.AccountEntity;
import com.luzh.bookkeep.entity.BillListEntity;
import com.luzh.bookkeep.ui.main.fragment.AccountFragmentViewModel;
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

public class AccountListRecycleViewModel extends MultiItemViewModel<AccountFragmentViewModel> {


    public ObservableField<String> accountName = new ObservableField<>("");
    public ObservableField<String> accountType = new ObservableField<>("");
    public ObservableField<String> accountBalance = new ObservableField<>("0.00");
    public ObservableField<String> accountIcon = new ObservableField<>("");
    public ObservableField<String> accountRemark = new ObservableField<>("");

    private AccountEntity accountEntity;

    public AccountListRecycleViewModel(@NonNull AccountFragmentViewModel viewModel, AccountEntity accountEntity) {
        super(viewModel);

        this.accountEntity = accountEntity;

        accountName.set(accountEntity.accountName);
        accountType.set(accountEntity.accountType);
        accountBalance.set("¥" + accountEntity.accountBalance);
        accountIcon.set("http://pics.jjsos.cn/"+accountEntity.accountIcon);
        accountRemark.set(accountEntity.accountRemark);


    }

    //条目的点击事件
    public BindingCommand itemClick = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            viewModel.editAccount(accountEntity);

            ToastUtils.showShort("点击了：" + accountName.get());

        }
    });

    // 删除账户
    public BindingCommand deleteCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            // TODO: 删除账户
            viewModel.deleteAccount(accountEntity);
            viewModel.loadAllAccounts();
            ToastUtils.showShort("删除成功");
        }
    });
}
