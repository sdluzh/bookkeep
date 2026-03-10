package com.luzh.bookkeep.ui.mi.classmamagent;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;

import com.luzh.bookkeep.entity.BillClassTypeEntity;

import me.luzh.mvvmhabit.base.ItemViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;

public class ClassManagentItemViewModel extends ItemViewModel<ClassManagentViewModel> {

    public ObservableField<BillClassTypeEntity> mBillClassTypeEntity = new ObservableField<>();
    public ObservableField<String> name = new ObservableField<>();
    public ObservableField<String> icon = new ObservableField<>();
    public ObservableField<String> id = new ObservableField<>("");
    
    public ClassManagentItemViewModel(@NonNull ClassManagentViewModel viewModel) {
        super(viewModel);
    }

    public ClassManagentItemViewModel(@NonNull ClassManagentViewModel viewModel, int id, BillClassTypeEntity billClassTypeEntity) {
        super(viewModel);
        this.mBillClassTypeEntity.set(billClassTypeEntity);
        this.name.set(billClassTypeEntity.billName);
        this.id.set(id + "");
        this.icon.set("http://pics.jjsos.cn/" + billClassTypeEntity.billIcon);
    }

    public BindingCommand itemClick = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            viewModel.editCategory(mBillClassTypeEntity.get());
        }
    });

    public BindingCommand deleteClick = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            viewModel.deleteCategory(mBillClassTypeEntity.get().id);
        }
    });
}
