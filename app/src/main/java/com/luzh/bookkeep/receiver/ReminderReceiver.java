package com.luzh.bookkeep.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.os.Build;

import androidx.core.app.NotificationCompat;

import com.luzh.bookkeep.R;
import com.luzh.bookkeep.ui.main.MainActivity;

public class ReminderReceiver extends BroadcastReceiver {
    
    public static final String CHANNEL_ID = "reminder_channel";
    public static final String ACTION_REMINDER = "com.luzh.bookkeep.action.REMINDER";
    public static final String ACTION_CUSTOM_REMINDER = "com.luzh.bookkeep.action.CUSTOM_REMINDER";
    
    @Override
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (ACTION_REMINDER.equals(action)) {
            showNotification(
                context, 
                intent.getStringExtra("title"), 
                intent.getStringExtra("content")
            );
        } else if (ACTION_CUSTOM_REMINDER.equals(action)) {
            showNotification(
                context, 
                intent.getStringExtra("title"), 
                intent.getStringExtra("content"),
                intent.getIntExtra("reminder_id", 0)
            );
        }
    }
    
    private void showNotification(Context context, String title, String content) {
        showNotification(context, title, content, 0);
    }
    
    private void showNotification(Context context, String title, String content, int notificationId) {
        // 创建通知渠道
        createNotificationChannel(context);
        
        // 创建点击意图
        Intent intent = new Intent(context, MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(
            context, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT);
        
        // 构建通知
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle(title)
            .setContentText(content)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent);
        
        // 发送通知
        NotificationManager manager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        if (manager != null) {
            int id = notificationId > 0 ? notificationId : (int) System.currentTimeMillis();
            manager.notify(id, builder.build());
        }
    }
    
    private void createNotificationChannel(Context context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                CHANNEL_ID,
                "提醒通知",
                NotificationManager.IMPORTANCE_DEFAULT);
            channel.setDescription("用于记账提醒");
            
            NotificationManager manager = context.getSystemService(NotificationManager.class);
            if (manager != null) {
                manager.createNotificationChannel(channel);
            }
        }
    }
}

