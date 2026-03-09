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

/**
 * Created by goldze on 2017/7/17.
 */

public class NotificationViewModel extends BaseViewModel {

    private int mType = -1;

    private BillRepository billRepository;

    List<BillClassTypeEntity> billClassTypeEntities;


    //使用Observable
    public SingleLiveEvent<Boolean> requestCameraPermissions = new SingleLiveEvent<>();
    //使用LiveData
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
    //给RecyclerView添加ItemBinding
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
        List<String> test = new ArrayList<>();
        test.add("测试一");
        test.add("测试二");
        test.add("测试三");
        for (String s : test) {
            NotificationItemViewModel itemViewModel = new NotificationItemViewModel(this,s);
            observableList.add(itemViewModel);
        }
    }

}
