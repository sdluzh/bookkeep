package com.luzh.bookkeep.ui.account.transaction;

import android.app.Application;
import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;

import com.luzh.bookkeep.BR;
import com.luzh.bookkeep.R;
import com.luzh.bookkeep.data.DemoRepository;
import com.luzh.bookkeep.data.db.BillRepository;
import com.luzh.bookkeep.entity.AccountTransactionEntity;

import java.util.List;

import me.luzh.mvvmhabit.base.BaseViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;
import me.luzh.mvvmhabit.bus.event.SingleLiveEvent;
import me.tatarka.bindingcollectionadapter2.ItemBinding;

public class TransactionViewModel extends BaseViewModel<DemoRepository> {


    Context mContext;
    private BillRepository billRepository;

    public ObservableField<Boolean> empty =  new ObservableField<>(false);//



    // 交易记录列表
    public ObservableList<AccountTransactionItemViewModel> transactionList = new ObservableArrayList<>();
    public ItemBinding<AccountTransactionItemViewModel> transactionItemBinding = ItemBinding.of(BR.viewModel, R.layout.item_transaction);

    public UIChangeObservable uc = new UIChangeObservable();

    public BillRepository getBillRepository() {
        return billRepository;
    }


    public static class UIChangeObservable {
        public SingleLiveEvent<Integer> shotEvent = new SingleLiveEvent<>();
    }


    public TransactionViewModel(@NonNull Application application, DemoRepository model) {
        super(application, model);
        billRepository = new BillRepository(application);

    }


    public BindingCommand backOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            finish();
        }
    });

    public void initContext(Context mContext) {
        this.mContext = mContext;
    }


    /**
     * 获取账户交易记录
     */
    public void loadAccountTransactions() {
        try {
            List<AccountTransactionEntity> transactions = billRepository.getAccountTransactionsAll();

            transactionList.clear();
            for (AccountTransactionEntity transaction : transactions) {
                AccountTransactionItemViewModel item = new AccountTransactionItemViewModel(this, transaction);
                transactionList.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
            Log.e("Account", "加载交易记录失败：" + e.getMessage());
        }
    }

}
