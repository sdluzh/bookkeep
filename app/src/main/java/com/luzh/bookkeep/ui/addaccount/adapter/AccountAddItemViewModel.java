package com.luzh.bookkeep.ui.addaccount.adapter;

import android.util.Log;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;

import com.luzh.bookkeep.ui.addaccount.AccountAddViewModel;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import me.luzh.mvvmhabit.base.ItemViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;

public class AccountAddItemViewModel extends ItemViewModel<AccountAddViewModel> {
    public String text;

    public ObservableField<String> billMoney =  new ObservableField<>("");
    public ObservableField<String> addBillTime =  new ObservableField<>("今天");
    public ObservableField<String> addBillSort =  new ObservableField<>("暂无");
    public ObservableField<String> addBillSortTwo =  new ObservableField<>("伙食费");

    public ObservableField<String> addBillPhoto =  new ObservableField<>("");
    public ObservableField<String> addBillPhotoLocal =  new ObservableField<>("");
    public ObservableField<String> etRemark =  new ObservableField<>("");





    public AccountAddItemViewModel(@NonNull AccountAddViewModel viewModel, String text) {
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
//            viewModel.showAccountAddClassDialog("");
            viewModel.showAccountAddClassDialog(text);
        }
    });
    public BindingCommand AddBillSortOneOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            //点击之后将逻辑转到activity中处理
            Log.e("AddBillPhotoOnClickCommand", "AddBillPhotoOnClickCommand");
//            viewModel.showAccountAddClassDialog("1");
        }
    });
    public BindingCommand AddBillSortTwoOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            //点击之后将逻辑转到activity中处理
            Log.e("AddBillPhotoOnClickCommand", "AddBillPhotoOnClickCommand");
//            viewModel.showAccountAddClassDialog("2");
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
