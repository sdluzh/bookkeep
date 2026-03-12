package com.luzh.bookkeep.ui.mi.setting;

import android.app.Application;

import androidx.annotation.NonNull;

import com.luzh.bookkeep.data.DemoRepository;
import com.luzh.bookkeep.data.db.BillRepository;
import com.luzh.bookkeep.ui.login.LoginActivity;
import com.luzh.bookkeep.ui.mi.notification.NotificationActivity;

import me.luzh.mvvmhabit.base.BaseModel;
import me.luzh.mvvmhabit.base.BaseViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;
import me.luzh.mvvmhabit.bus.event.SingleLiveEvent;

public class SettingViewModel extends BaseViewModel<DemoRepository> {


    private BillRepository billRepository;

    public SettingViewModel(@NonNull Application application, DemoRepository model) {
        super(application, model);
        billRepository = new BillRepository(getApplication());
    }



    public BindingCommand backOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            finish();
        }
    });
    
    public BindingCommand modifyPasswordClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            
        }
    });
    
    public BindingCommand notificationSettingClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            startActivity(NotificationActivity.class);
        }
    });
    
    public BindingCommand aboutClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            
        }
    });
    
    public BindingCommand clearCacheClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            
        }
    });
    
    public BindingCommand logoutClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            model.saveToken("");
            startActivity(LoginActivity.class);
            finish();
        }
    });


}
