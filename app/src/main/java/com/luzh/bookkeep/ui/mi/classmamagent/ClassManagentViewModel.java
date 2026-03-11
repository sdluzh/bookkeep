package com.luzh.bookkeep.ui.mi.classmamagent;

import android.app.Application;
import android.os.Bundle;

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

public class ClassManagentViewModel extends BaseViewModel {

    public int mType = -1;

    private BillRepository billRepository;

    List<BillClassTypeEntity> billClassTypeEntities;

    public UIChangeObservable uc = new UIChangeObservable();

    public class UIChangeObservable {
        public SingleLiveEvent<Boolean> refreshing = new SingleLiveEvent<>();

    }
    public ClassManagentViewModel(@NonNull Application application, BaseModel model) {
        super(application, model);
        billRepository = new BillRepository(getApplication());
        billClassTypeEntities = new ArrayList<>();
    }

    public ObservableList<ClassManagentItemViewModel> observableList = new ObservableArrayList<>();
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
            Bundle bundle = new Bundle();
            bundle.putInt("type", mType);
            bundle.putInt("operation", CategoryEditActivity.OPERATION_ADD);
            startActivity(CategoryEditActivity.class, bundle);
        }
    });

    void onTypeChange(int type) {
//        if (type == mType) {
//            uc.refreshing.setValue(true);
//            return;
//        }
        observableList.clear();
        mType = type;
        refreshData();
    }

    private void refreshData() {
        if (mType == BillClassTypeEntity.TYPE_EXPENSE || mType == BillClassTypeEntity.TYPE_INCOME) {
            billClassTypeEntities = billRepository.loadAllCategory(mType);
            for (int i = 0; i < billClassTypeEntities.size(); i++) {
                ClassManagentItemViewModel itemViewModel = new ClassManagentItemViewModel(this, i + 1, billClassTypeEntities.get(i));
                observableList.add(itemViewModel);
            }
            uc.refreshing.setValue(true);
        }
    }

    public void deleteCategory(int id) {
        BillClassTypeEntity entity = billRepository.getBillClassTypeById(id);
        if (entity != null) {
            billRepository.deleteCategory(entity);
        }
        uc.refreshing.setValue(true);
    }

    public void editCategory(BillClassTypeEntity entity) {
        Bundle bundle = new Bundle();
        bundle.putInt("type", mType);
        bundle.putInt("operation", CategoryEditActivity.OPERATION_EDIT);
        bundle.putSerializable("category", entity);
        startActivity(CategoryEditActivity.class, bundle);
    }
}
