package com.luzh.bookkeep.ui.main.fragment;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;

import com.luzh.bookkeep.BR;
import com.luzh.bookkeep.R;
import com.luzh.bookkeep.data.DemoRepository;
import com.luzh.bookkeep.data.db.BillRepository;
import com.luzh.bookkeep.entity.AccountEntity;
import com.luzh.bookkeep.entity.AccountTransactionEntity;
import com.luzh.bookkeep.ui.account.AccountEditActivity;
import com.luzh.bookkeep.ui.account.AccountEditViewModel;
import com.luzh.bookkeep.ui.main.adapter.AccountListRecycleViewModel;
import com.luzh.bookkeep.ui.main.adapter.BillListRecycleItemViewModel;

import java.io.Serializable;
import java.text.DecimalFormat;
import java.util.List;

import me.luzh.mvvmhabit.base.BaseViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;
import me.luzh.mvvmhabit.bus.event.SingleLiveEvent;
import me.tatarka.bindingcollectionadapter2.ItemBinding;
import me.tatarka.bindingcollectionadapter2.OnItemBind;

public class AccountFragmentViewModel extends BaseViewModel<DemoRepository> {

    private BillRepository billRepository;
    private DecimalFormat decimalFormat = new DecimalFormat("0.00");
    public Context mContext;

    // 总资产
    public ObservableField<String> totalAssets = new ObservableField<>("¥0.00");
    public ObservableField<String> assetCount = new ObservableField<>("共 0 个账户");

    // 各类资产
    public ObservableField<String> cashAssets = new ObservableField<>("¥0.00");
    public ObservableField<String> bankCardAssets = new ObservableField<>("¥0.00");
    public ObservableField<String> alipayAssets = new ObservableField<>("¥0.00");
    public ObservableField<String> wechatAssets = new ObservableField<>("¥0.00");
    public ObservableField<String> investmentAssets = new ObservableField<>("¥0.00");
    public ObservableField<String> otherAssets = new ObservableField<>("¥0.00");


    public SingleLiveEvent<List<AccountTransactionEntity>> transactionList = new SingleLiveEvent<>();


    //给RecyclerView添加ObservableList
    public ObservableList<AccountListRecycleViewModel> observableList = new ObservableArrayList<>();
    //RecyclerView多布局添加ItemBinding
    public ItemBinding<AccountListRecycleViewModel> itemBinding = ItemBinding.of(new OnItemBind<AccountListRecycleViewModel>() {
        @Override
        public void onItemBind(@NonNull ItemBinding itemBinding, int position, AccountListRecycleViewModel item) {
            itemBinding.set(BR.viewModel, R.layout.item_account_list);
        }
    });
    public AccountFragmentViewModel(@NonNull Application application) {
        super(application);
        billRepository = new BillRepository(application);
    }

    public AccountFragmentViewModel(@NonNull Application application, DemoRepository model) {
        super(application, model);
        billRepository = new BillRepository(application);
    }

    public void initContext(Context context) {
        this.mContext = context;
    }

    public BindingCommand gobackCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {

        }
    });
    /**
     * 初始化数据
     */
    public void initData() {
        loadAllAccounts();
    }

    /**
     * 加载所有账户
     */
    public void loadAllAccounts() {
        try {
            List<AccountEntity> accounts = billRepository.getAllAccounts();
            Log.d("Account", "账户数量：" + accounts.size());

            // 计算总资产
            double totalBalance = billRepository.getTotalBalance();
            totalAssets.set("¥" + decimalFormat.format(totalBalance));
            assetCount.set("共 " + accounts.size() + " 个账户");

            // 计算各类资产
            cashAssets.set("¥" + decimalFormat.format(billRepository.getBalanceByType("现金")));
            bankCardAssets.set("¥" + decimalFormat.format(billRepository.getBalanceByType("银行卡")));
            alipayAssets.set("¥" + decimalFormat.format(billRepository.getBalanceByType("支付宝")));
            wechatAssets.set("¥" + decimalFormat.format(billRepository.getBalanceByType("微信")));
            investmentAssets.set("¥" + decimalFormat.format(billRepository.getBalanceByType("理财")));
            otherAssets.set("¥" + decimalFormat.format(billRepository.getBalanceByType("其他")));

            // 添加到列表
            observableList.clear();
            for (AccountEntity account : accounts) {
                AccountListRecycleViewModel item = new AccountListRecycleViewModel(this, account);
                observableList.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
            Log.e("Account", "加载账户失败：" + e.getMessage());
        }
    }

    /**
     * 获取账户交易记录
     */
    public void loadAccountTransactions(int accountId) {
        try {
            List<AccountTransactionEntity> transactions = billRepository.getAccountTransactionsByAccountId(accountId);
            transactionList.setValue(transactions);
        } catch (Exception e) {
            e.printStackTrace();
            Log.e("Account", "加载交易记录失败：" + e.getMessage());
        }
    }



    public BindingCommand refreshCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            loadAllAccounts();
        }
    });

    public BindingCommand addAccountCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            // TODO: 跳转到添加资产页面
            startActivity(AccountEditActivity.class);
        }
    });


    public void deleteAccount(AccountEntity accountEntity) {
        billRepository.deleteAccount(accountEntity);
    }

    public void editAccount(AccountEntity accountEntity) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("extra_account_entity", (Serializable) accountEntity);
        startActivity(AccountEditActivity.class,  bundle );
    }
}
