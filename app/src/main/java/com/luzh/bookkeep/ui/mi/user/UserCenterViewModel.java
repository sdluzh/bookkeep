package com.luzh.bookkeep.ui.mi.user;

import android.app.Application;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;

import com.luzh.bookkeep.data.db.BillRepository;
import com.luzh.bookkeep.ui.mi.setting.SettingActivity;

import me.luzh.mvvmhabit.base.BaseModel;
import me.luzh.mvvmhabit.base.BaseViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;
import me.luzh.mvvmhabit.bus.event.SingleLiveEvent;

public class UserCenterViewModel extends BaseViewModel {


    private BillRepository billRepository;
    
    public ObservableField<String> userName = new ObservableField<>("用户");
    public ObservableField<String> userId = new ObservableField<>("123456");
    public ObservableField<String> totalExpense = new ObservableField<>("0.00");
    public ObservableField<String> totalIncome = new ObservableField<>("0.00");
    public ObservableField<String> billCount = new ObservableField<>("0");
    public ObservableField<Integer> userIdVisible = new ObservableField<>(View.GONE);


    public SingleLiveEvent<Boolean> requestCameraPermissions = new SingleLiveEvent<>();
    
    public SingleLiveEvent<String> loadUrlEvent = new SingleLiveEvent<>();

    public UserCenterViewModel(@NonNull Application application) {
        super(application);
    }
    
    public UserCenterViewModel(@NonNull Application application, BaseModel model) {
        super(application, model);
        billRepository = new BillRepository(getApplication());
        loadData();
    }
    
    private void loadData() {
        
    }


    public BindingCommand backOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            finish();
        }
    });
    
    public BindingCommand avatarClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            
        }
    });
    
    public BindingCommand editProfileClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            
        }
    });
    
    public BindingCommand accountSecurityClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            
        }
    });
    
    public BindingCommand settingClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            startActivity(SettingActivity.class);
        }
    });


}
