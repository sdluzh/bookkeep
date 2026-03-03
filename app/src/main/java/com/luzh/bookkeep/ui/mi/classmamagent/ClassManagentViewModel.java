package com.luzh.bookkeep.ui.mi.classmamagent;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableList;

import com.luzh.bookkeep.BR;
import com.luzh.bookkeep.R;
import com.luzh.bookkeep.data.db.BillRepository;
import com.luzh.bookkeep.entity.BillClassTypeEntity;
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

public class ClassManagentViewModel extends BaseViewModel {

    private int mType = -1;

    private BillRepository billRepository;

    List<BillClassTypeEntity> billClassTypeEntities;


    //使用Observable
    public SingleLiveEvent<Boolean> requestCameraPermissions = new SingleLiveEvent<>();
    //使用LiveData
    public SingleLiveEvent<String> loadUrlEvent = new SingleLiveEvent<>();

    public ClassManagentViewModel(@NonNull Application application) {
        super(application);
    }
    public ClassManagentViewModel(@NonNull Application application, BaseModel model) {
        super(application, model);
        billRepository = new BillRepository(getApplication());
        billClassTypeEntities = new ArrayList<>();
    }


    public ObservableList<ClassManagentItemViewModel> observableList = new ObservableArrayList<>();
    //给RecyclerView添加ItemBinding
    public ItemBinding<ClassManagentItemViewModel> itemBinding = ItemBinding.of(BR.viewModel, R.layout.item_class_managent);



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
    /**
     * 刷新数据
     * @param type
     */
    void onTypeChange(int type) {
        if (type == mType) {
            return;
        }
        observableList.clear();
        mType = type;
        refreshData();
    }


    private void refreshData() {
        if (mType == BillClassTypeEntity.TYPE_EXPENSE || mType == BillClassTypeEntity.TYPE_INCOME) {
            billClassTypeEntities = billRepository.loadAllCategory(mType);
            for (int i = 0; i < billClassTypeEntities.size(); i++) {
                ClassManagentItemViewModel itemViewModel = new ClassManagentItemViewModel(this,i+1, billClassTypeEntities.get(i));
                observableList.add(itemViewModel);
            }
        }
    }

}
