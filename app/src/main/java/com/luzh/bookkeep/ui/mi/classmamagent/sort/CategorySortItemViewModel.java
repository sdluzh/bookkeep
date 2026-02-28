package com.luzh.bookkeep.ui.mi.classmamagent.sort;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;

import com.luzh.bookkeep.entity.BillClassTypeEntity;
import com.luzh.bookkeep.ui.mi.classmamagent.ClassManagentViewModel;

import me.luzh.mvvmhabit.base.ItemViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;

public class CategorySortItemViewModel extends ItemViewModel<CategorySortViewModel> {

    public ObservableField<BillClassTypeEntity> mBillClassTypeEntity = new ObservableField<>();
    public ObservableField<String> name = new ObservableField<>();

    public CategorySortItemViewModel(@NonNull CategorySortViewModel viewModel) {
        super(viewModel);
    }

    public CategorySortItemViewModel(@NonNull CategorySortViewModel viewModel, BillClassTypeEntity billClassTypeEntity) {
        super(viewModel);
        this.mBillClassTypeEntity.set(billClassTypeEntity);
        this.name.set(billClassTypeEntity.billClassName);
    }

    //条目的点击事件
    public BindingCommand itemClick = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
//            viewModel.selectPatient(mPrescriptionEntity.get());
        }
    });


}
