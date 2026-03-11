package com.luzh.bookkeep.ui.mi.reminder;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;

import com.luzh.bookkeep.entity.ReminderEntity;

import me.luzh.mvvmhabit.base.ItemViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;

public class ReminderItemViewModel extends ItemViewModel<ReminderViewModel> {
    public ObservableField<String> title = new ObservableField<>();
    public ObservableField<String> time = new ObservableField<>();
    public ObservableField<String> typeText = new ObservableField<>();
    public ObservableBoolean enabled = new ObservableBoolean(false);
    private ReminderEntity entity;

    public ReminderItemViewModel(@NonNull ReminderViewModel viewModel) {
        super(viewModel);
    }

    public ReminderItemViewModel(@NonNull ReminderViewModel viewModel, ReminderEntity entity) {
        super(viewModel);
        this.entity = entity;
        this.title.set(entity.title);
        this.time.set(entity.time);
        this.enabled.set(entity.enabled);
        this.typeText.set(getTypeText(entity.type));
    }

    private String getTypeText(int type) {
        switch (type) {
            case ReminderEntity.TYPE_DAILY:
                return "每日提醒";
            case ReminderEntity.TYPE_BUDGET:
                return "预算提醒";
            case ReminderEntity.TYPE_OVERDUE:
                return "逾期提醒";
            default:
                return "自定义提醒";
        }
    }

    public BindingCommand switchChangeCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            viewModel.toggleReminderEnabled(entity, enabled.get());
        }
    });

    public BindingCommand deleteCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            viewModel.deleteReminder(entity);
        }
    });
}
