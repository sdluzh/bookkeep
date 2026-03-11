package com.luzh.bookkeep.ui.mi.reminder;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.Application;
import android.app.PendingIntent;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.view.WindowManager;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.ObservableList;
import androidx.databinding.Observable.OnPropertyChangedCallback;

import com.luzh.bookkeep.BR;
import com.luzh.bookkeep.R;
import com.luzh.bookkeep.data.db.BillRepository;
import com.luzh.bookkeep.entity.ReminderEntity;
import com.luzh.bookkeep.receiver.ReminderReceiver;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import me.luzh.mvvmhabit.base.BaseModel;
import me.luzh.mvvmhabit.base.BaseViewModel;
import me.luzh.mvvmhabit.base.ItemViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;
import me.luzh.mvvmhabit.bus.event.SingleLiveEvent;
import me.luzh.mvvmhabit.utils.ToastUtils;
import me.tatarka.bindingcollectionadapter2.ItemBinding;

public class ReminderViewModel extends BaseViewModel {

    private BillRepository billRepository;
    private AlarmManager alarmManager;

    public ObservableBoolean reminderEnabled = new ObservableBoolean(true);
    public ObservableBoolean dailyReminderEnabled = new ObservableBoolean(false);
    public ObservableBoolean budgetReminderEnabled = new ObservableBoolean(false);
    public ObservableBoolean overdueReminderEnabled = new ObservableBoolean(false);
    
    public ObservableField<String> dailyReminderTime = new ObservableField<>("08:00");
    public ObservableField<String> budgetWarningPercent = new ObservableField<>("80%");
    
    public ObservableInt customReminderCount = new ObservableInt(0);
    public ObservableField<String> customReminderCountString = new ObservableField<>("0 个");

    public ObservableList<ReminderItemViewModel> reminderList = new ObservableArrayList<>();
    public ItemBinding<ReminderItemViewModel> itemBinding = ItemBinding.of(BR.viewModel, R.layout.item_reminder);

    public SingleLiveEvent<String> toastEvent = new SingleLiveEvent<>();

    private Calendar timePickerCalendar = Calendar.getInstance();
    private boolean isSavingSettings = false;
    private Context mContext;

    public ReminderViewModel(@NonNull Application application, BaseModel model) {
        super(application, model);
        billRepository = new BillRepository(application);
        alarmManager = (AlarmManager) application.getSystemService(Context.ALARM_SERVICE);
        loadReminders();
        initListeners();
    }



    private void initListeners() {
        reminderEnabled.addOnPropertyChangedCallback(new OnPropertyChangedCallback() {
            @Override
            public void onPropertyChanged(androidx.databinding.Observable sender, int propertyId) {
                if (!isSavingSettings) {
                    saveReminderSettings();
                }
            }
        });
        
        dailyReminderEnabled.addOnPropertyChangedCallback(new OnPropertyChangedCallback() {
            @Override
            public void onPropertyChanged(androidx.databinding.Observable sender, int propertyId) {
                if (dailyReminderEnabled.get()) {
                    scheduleDailyReminder(dailyReminderTime.get());
                } else {
                    cancelDailyReminder();
                }
            }
        });
    }

    public BindingCommand backOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            finish();
        }
    });

    public BindingCommand addReminderCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            showAddReminderDialog();
        }
    });

    public BindingCommand enabledChangeCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            saveReminderSettings();
        }
    });

    public BindingCommand setDailyTimeCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            showTimePicker(dailyReminderTime);
        }
    });

    public BindingCommand setBudgetPercentCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            showBudgetPercentDialog();
        }
    });

    private void showTimePicker(ObservableField<String> timeField) {
        if (mContext == null) {
            return;
        }

        try {
            String[] timeParts = timeField.get().split(":");
            int hour = Integer.parseInt(timeParts[0]);
            int minute = Integer.parseInt(timeParts[1]);

            TimePickerDialog timePickerDialog = new TimePickerDialog(
                    mContext,
                (view, selectedHour, selectedMinute) -> {
                    String formattedTime = String.format(Locale.CHINA, "%02d:%02d", selectedHour, selectedMinute);
                    timeField.set(formattedTime);
                    if (timeField == dailyReminderTime && dailyReminderEnabled.get()) {
                        scheduleDailyReminder(formattedTime);
                    }
                    saveReminderSettings();
                },
                hour,
                minute,
                true
            );
            timePickerDialog.show();
        } catch (WindowManager.BadTokenException e) {
            e.printStackTrace();
            toastEvent.setValue("无法显示时间选择器");
        }
    }

    private void showBudgetPercentDialog() {
        if (mContext == null) {
            return;
        }

        try {
            String currentPercent = budgetWarningPercent.get().replace("%", "");
            int currentPercentInt = Integer.parseInt(currentPercent);

            android.widget.EditText editText = new android.widget.EditText(mContext);
            editText.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);
            editText.setText(String.valueOf(currentPercentInt));
            editText.setHint("请输入百分比 (1-100)");

            new AlertDialog.Builder(mContext)
                .setTitle("设置预算超支比例")
                .setMessage("当预算使用超过多少比例时提醒你？")
                .setView(editText)
                .setPositiveButton("确定", (dialog, which) -> {
                    try {
                        int percent = Integer.parseInt(editText.getText().toString().trim());
                        if (percent >= 1 && percent <= 100) {
                            budgetWarningPercent.set(percent + "%");
                            saveReminderSettings();
                            toastEvent.setValue("设置成功");
                        } else {
                            toastEvent.setValue("请输入 1-100 之间的数字");
                        }
                    } catch (NumberFormatException e) {
                        toastEvent.setValue("请输入有效数字");
                    }
                })
                .setNegativeButton("取消", null)
                .show();
        } catch (WindowManager.BadTokenException e) {
            e.printStackTrace();
            toastEvent.setValue("无法显示对话框");
        }
    }

    private void showAddReminderDialog() {
        if (mContext == null) {
            return;
        }

        try {
            android.widget.EditText editTextTitle = new android.widget.EditText(mContext);
            editTextTitle.setHint("提醒标题，如：还信用卡");
            
            android.widget.EditText editTextContent = new android.widget.EditText(mContext);
            editTextContent.setHint("提醒内容");
            editTextContent.setLines(3);

            android.widget.LinearLayout layout = new android.widget.LinearLayout(mContext);
            layout.setOrientation(android.widget.LinearLayout.VERTICAL);
            layout.setPadding(50, 40, 50, 10);
            layout.addView(editTextTitle);
            layout.addView(editTextContent);

            new AlertDialog.Builder(mContext)
                .setTitle("添加自定义提醒")
                .setView(layout)
                .setPositiveButton("确定", (dialog, which) -> {
                    String title = editTextTitle.getText().toString().trim();
                    String content = editTextContent.getText().toString().trim();
                    
                    if (title.isEmpty()) {
                        toastEvent.setValue("请输入提醒标题");
                        return;
                    }
                    
                    addCustomReminder(title, content, "09:00");
                })
                .setNegativeButton("取消", null)
                .show();
        } catch (WindowManager.BadTokenException e) {
            e.printStackTrace();
            toastEvent.setValue("无法显示对话框");
        }
    }

    private void addCustomReminder(String title, String content, String time) {
        String userId = billRepository.getCurrentUserId();
        String currentTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA).format(new Date());
        
        ReminderEntity reminder = new ReminderEntity();
        reminder.title = title;
        reminder.content = content;
        reminder.time = time;
        reminder.type = ReminderEntity.TYPE_CUSTOM;
        reminder.enabled = true;
        reminder.userId = userId;
        reminder.createTime = currentTime;
        reminder.updateTime = currentTime;
        
        long id = billRepository.addReminder(reminder);
        reminder.id = (int) id;
        
        loadReminders();
        scheduleCustomReminder(reminder);
        toastEvent.setValue("添加成功");
    }

    private void loadReminders() {
        String userId = billRepository.getCurrentUserId();
        List<ReminderEntity> reminders = billRepository.getRemindersByUserId(userId);
        customReminderCountString.set(reminders.size() + " 个");
        
        reminderList.clear();
        for (ReminderEntity entity : reminders) {
            reminderList.add(new ReminderItemViewModel(this, entity));
        }
    }

    private void saveReminderSettings() {
        isSavingSettings = true;
        
        // 保存设置到 SharedPreferences 或数据库
        android.content.SharedPreferences sp = getApplication().getSharedPreferences("reminder_settings", Context.MODE_PRIVATE);
        sp.edit()
            .putBoolean("reminder_enabled", reminderEnabled.get())
            .putBoolean("daily_reminder_enabled", dailyReminderEnabled.get())
            .putBoolean("budget_reminder_enabled", budgetReminderEnabled.get())
            .putString("daily_reminder_time", dailyReminderTime.get())
            .putString("budget_warning_percent", budgetWarningPercent.get())
            .apply();
        
        if (dailyReminderEnabled.get()) {
            scheduleDailyReminder(dailyReminderTime.get());
        } else {
            cancelDailyReminder();
        }
        
        isSavingSettings = false;
        toastEvent.setValue("设置已保存");
    }

    private void scheduleDailyReminder(String time) {
        if (alarmManager == null || mContext == null) {
            return;
        }

        String[] timeParts = time.split(":");
        int hour = Integer.parseInt(timeParts[0]);
        int minute = Integer.parseInt(timeParts[1]);

        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, hour);
        calendar.set(Calendar.MINUTE, minute);
        calendar.set(Calendar.SECOND, 0);

        // 如果时间已过，设置为明天
        if (calendar.getTimeInMillis() <= System.currentTimeMillis()) {
            calendar.add(Calendar.DAY_OF_MONTH, 1);
        }

        Intent intent = new Intent(mContext, ReminderReceiver.class);
        intent.setAction(ReminderReceiver.ACTION_REMINDER);
        intent.putExtra("title", "每日记账提醒");
        intent.putExtra("content", "别忘了记录今天的收支情况哦~");
        
        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                mContext, 0, intent, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);

        // 设置重复提醒，每天一次
        alarmManager.setRepeating(
            AlarmManager.RTC_WAKEUP,
            calendar.getTimeInMillis(),
            AlarmManager.INTERVAL_DAY,
            pendingIntent
        );
    }

    private void cancelDailyReminder() {
        if (alarmManager == null || mContext == null) {
            return;
        }

        Intent intent = new Intent(mContext, ReminderReceiver.class);
        intent.setAction(ReminderReceiver.ACTION_REMINDER);
        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                mContext, 0, intent, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
        
        alarmManager.cancel(pendingIntent);
    }

    private void scheduleCustomReminder(ReminderEntity reminder) {
        if (alarmManager == null || mContext == null) {
            return;
        }

        String[] timeParts = reminder.time.split(":");
        int hour = Integer.parseInt(timeParts[0]);
        int minute = Integer.parseInt(timeParts[1]);

        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, hour);
        calendar.set(Calendar.MINUTE, minute);
        calendar.set(Calendar.SECOND, 0);

        if (calendar.getTimeInMillis() <= System.currentTimeMillis()) {
            calendar.add(Calendar.DAY_OF_MONTH, 1);
        }

        Intent intent = new Intent(mContext, ReminderReceiver.class);
        intent.setAction(ReminderReceiver.ACTION_CUSTOM_REMINDER);
        intent.putExtra("title", reminder.title);
        intent.putExtra("content", reminder.content);
        intent.putExtra("reminder_id", reminder.id);
        
        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                mContext, reminder.id, intent, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);

        alarmManager.setRepeating(
            AlarmManager.RTC_WAKEUP,
            calendar.getTimeInMillis(),
            AlarmManager.INTERVAL_DAY,
            pendingIntent
        );
    }

    public void deleteReminder(ReminderEntity entity) {
        billRepository.deleteReminder(entity);
        cancelCustomReminder(entity);
        loadReminders();
        toastEvent.setValue("删除成功");
    }

    private void cancelCustomReminder(ReminderEntity entity) {
        if (alarmManager == null || mContext == null) {
            return;
        }

        Intent intent = new Intent(mContext, ReminderReceiver.class);
        intent.setAction(ReminderReceiver.ACTION_CUSTOM_REMINDER);
        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                mContext, entity.id, intent, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
        
        alarmManager.cancel(pendingIntent);
    }

    public void toggleReminderEnabled(ReminderEntity entity, boolean enabled) {
        entity.enabled = enabled;
        billRepository.updateReminder(entity);
        
        if (enabled) {
            scheduleCustomReminder(entity);
            toastEvent.setValue("已启用");
        } else {
            cancelCustomReminder(entity);
            toastEvent.setValue("已禁用");
        }
    }

    public void initContent(Context context) {
        this.mContext = context;
    }

    public static class ReminderItemViewModel extends ItemViewModel<ReminderViewModel> {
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
}
