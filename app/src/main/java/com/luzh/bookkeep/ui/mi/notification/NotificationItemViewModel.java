package com.luzh.bookkeep.ui.mi.notification;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;

import me.luzh.mvvmhabit.base.ItemViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;

public class NotificationItemViewModel extends ItemViewModel<NotificationViewModel> {

    public ObservableField<String> name = new ObservableField<>();

    public NotificationItemViewModel(@NonNull NotificationViewModel viewModel) {
        super(viewModel);
    }
    public NotificationItemViewModel(@NonNull NotificationViewModel viewModel,String name) {
        super(viewModel);
        this.name.set(name);
    }
    //条目的点击事件
    public BindingCommand itemClick = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
        }
    });


}
