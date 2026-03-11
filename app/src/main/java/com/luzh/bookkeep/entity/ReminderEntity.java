package com.luzh.bookkeep.entity;


import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "reminder")
public class ReminderEntity {

    @PrimaryKey(autoGenerate = true)
    public Integer id;

    @ColumnInfo(name = "title")
    public String title;

    @ColumnInfo(name = "content")
    public String content;

    @ColumnInfo(name = "time")
    public String time;

    @ColumnInfo(name = "type")
    public int type;

    @ColumnInfo(name = "enabled")
    public boolean enabled;

    @ColumnInfo(name = "user_id")
    public String userId;

    @ColumnInfo(name = "create_time")
    public String createTime;

    @ColumnInfo(name = "update_time")
    public String updateTime;

    public static final int TYPE_DAILY = 1;
    public static final int TYPE_BUDGET = 2;
    public static final int TYPE_OVERDUE = 3;
    public static final int TYPE_CUSTOM = 4;


    public ReminderEntity() {
    }
    @Ignore
    public ReminderEntity(Integer id, String title, String content, String time, int type, boolean enabled, String userId, String createTime, String updateTime) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.time = time;
        this.type = type;
        this.enabled = enabled;
        this.userId = userId;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }

    @Override
    public String toString() {
        return "ReminderEntity{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", time='" + time + '\'' +
                ", type=" + type +
                ", enabled=" + enabled +
                ", userId='" + userId + '\'' +
                ", createTime='" + createTime + '\'' +
                ", updateTime='" + updateTime + '\'' +
                '}';
    }
}
