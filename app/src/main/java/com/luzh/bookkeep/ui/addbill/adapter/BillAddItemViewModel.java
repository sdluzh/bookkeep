package com.luzh.bookkeep.ui.addbill.adapter;

import android.util.Log;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;

import com.luzh.bookkeep.entity.AccountEntity;
import com.luzh.bookkeep.ui.addbill.BillAddViewModel;

import java.text.SimpleDateFormat;
import java.util.Locale;

import me.luzh.mvvmhabit.base.ItemViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;

public class BillAddItemViewModel extends ItemViewModel<BillAddViewModel> {
    public String text;

    public ObservableField<String> billMoney =  new ObservableField<>("");
    public ObservableField<String> addBillTime =  new ObservableField<>("今天");
    public ObservableField<String> addBillAccount =  new ObservableField<>("暂无");
    public ObservableField<String> addBillClass =  new ObservableField<>("伙食费");

    public ObservableField<String> addBillPhoto =  new ObservableField<>("");
    public ObservableField<String> addBillPhotoLocal =  new ObservableField<>("");
    public ObservableField<String> etRemark =  new ObservableField<>("");


    public AccountEntity selectedAccount;


    public BillAddItemViewModel(@NonNull BillAddViewModel viewModel, String text) {
        super(viewModel);
        this.text = text;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.CHINA);
        String dateTimeStr = sdf.format( System.currentTimeMillis());
        addBillTime.set(dateTimeStr);
    }


    public BindingCommand AddBillPhotoOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            //点击之后将逻辑转到activity中处理
            Log.e("AddBillPhotoOnClickCommand", "AddBillPhotoOnClickCommand");
            viewModel.addBillPhoto();
        }
    });

    public BindingCommand AddBillTimeOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            //点击之后将逻辑转到activity中处理
            Log.e("AddBillPhotoOnClickCommand", "AddBillPhotoOnClickCommand");
            viewModel.timePicker();
        }
    });
    public BindingCommand AddBillSortOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            //点击之后将逻辑转到activity中处理
            Log.e("AddBillPhotoOnClickCommand", "AddBillPhotoOnClickCommand");
            viewModel.showAccountAddClassDialog(text);
        }
    });
    public BindingCommand AddBillAccountOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            //点击之后将逻辑转到activity中处理
            viewModel.showAccountSelectDialog();
        }
    });

    public BindingCommand DeleteBillPhotoOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            //点击之后将逻辑转到activity中处理
            viewModel.addBillPhoto();
        }
    });




}
