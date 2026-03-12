package com.luzh.bookkeep.ui.mi.notification;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableList;

import com.luzh.bookkeep.BR;
import com.luzh.bookkeep.R;
import com.luzh.bookkeep.data.db.BillRepository;
import com.luzh.bookkeep.entity.BillClassTypeEntity;
import com.luzh.bookkeep.ui.mi.classmamagent.ClassManagentItemViewModel;
import com.luzh.bookkeep.ui.mi.classmamagent.edit.CategoryEditActivity;

import java.util.ArrayList;
import java.util.List;

import me.luzh.mvvmhabit.base.BaseModel;
import me.luzh.mvvmhabit.base.BaseViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;
import me.luzh.mvvmhabit.bus.event.SingleLiveEvent;
import me.tatarka.bindingcollectionadapter2.ItemBinding;

public class NotificationViewModel extends BaseViewModel {

    private int mType = -1;

    private BillRepository billRepository;

    List<BillClassTypeEntity> billClassTypeEntities;


    public SingleLiveEvent<Boolean> requestCameraPermissions = new SingleLiveEvent<>();
    
    public SingleLiveEvent<String> loadUrlEvent = new SingleLiveEvent<>();

    public NotificationViewModel(@NonNull Application application) {
        super(application);
    }
    
    public NotificationViewModel(@NonNull Application application, BaseModel model) {
        super(application, model);
        billRepository = new BillRepository(getApplication());
        billClassTypeEntities = new ArrayList<>();
    }


    public ObservableList<NotificationItemViewModel> observableList = new ObservableArrayList<>();
    
    public ItemBinding<NotificationItemViewModel> itemBinding = ItemBinding.of(BR.viewModel, R.layout.item_notification);



    public BindingCommand backOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            finish();
        }
    });

    public BindingCommand addClassOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            startActivity(CategoryEditActivity.class);
        }
    });


    public void initData() {
        List<NotificationData> notifications = new ArrayList<>();
        notifications.add(new NotificationData(R.mipmap.icon_mi_remind, "系统通知", "欢迎使用记账本应用！", "2024-03-12 10:00"));
        notifications.add(new NotificationData(R.mipmap.icon_mi_budget, "预算提醒", "您本月的支出已接近预算上限。", "2024-03-12 09:30"));
        notifications.add(new NotificationData(R.mipmap.icon_bill_list, "账单提醒", "您有一笔待确认的支出账单。", "2024-03-11 18:20"));
        
        for (NotificationData data : notifications) {
            NotificationItemViewModel itemViewModel = new NotificationItemViewModel(
                this, 
                data.title, 
                data.content, 
                data.time, 
                data.iconResId
            );
            observableList.add(itemViewModel);
        }
    }
    
    public static class NotificationData {
        public int iconResId;
        public String title;
        public String content;
        public String time;
        
        public NotificationData(int iconResId, String title, String content, String time) {
            this.iconResId = iconResId;
            this.title = title;
            this.content = content;
            this.time = time;
        }
    }

}
