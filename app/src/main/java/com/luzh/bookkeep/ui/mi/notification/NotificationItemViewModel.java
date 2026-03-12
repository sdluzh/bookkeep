package com.luzh.bookkeep.ui.mi.notification;

import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;

import me.luzh.mvvmhabit.base.ItemViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;

public class NotificationItemViewModel extends ItemViewModel<NotificationViewModel> {

    public ObservableField<String> title = new ObservableField<>();
    public ObservableField<String> content = new ObservableField<>();
    public ObservableField<String> time = new ObservableField<>();
    public ObservableField<Integer> iconResId = new ObservableField<>();

    public NotificationItemViewModel(@NonNull NotificationViewModel viewModel) {
        super(viewModel);
    }
    
    public NotificationItemViewModel(@NonNull NotificationViewModel viewModel, String title, String content, String time, Integer iconResId) {
        super(viewModel);
        this.title.set(title);
        this.content.set(content);
        this.time.set(time);
        this.iconResId.set(iconResId);

    }
    
    public void bindImageView(ImageView imageView) {
        Integer resId = iconResId.get();
        if (resId != null && resId != 0) {
            imageView.setImageResource(resId);
        }
    }
    
    public BindingCommand itemClick = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            
        }
    });


}
