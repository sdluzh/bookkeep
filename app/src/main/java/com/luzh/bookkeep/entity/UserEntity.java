package com.luzh.bookkeep.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "user")
public class UserEntity {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    public Integer id;

    @ColumnInfo(name = "user_id")
    public String userId;

    @ColumnInfo(name = "username")
    public String username;

    @ColumnInfo(name = "password")
    public String password;
    @ColumnInfo(name = "salt")
    public String salt;

    @ColumnInfo(name = "tel")
    public String tel;

    /**
     * 昵称
     */
    @ColumnInfo(name = "nickname")
    private String nickname;




    @ColumnInfo(name = "email")
    public String email;
    @ColumnInfo(name = "token")
    public String token;
    @ColumnInfo(name = "avatar")
    public String avatar;



    /**
     * 性别 0-未知 1-男 2-女
     */
    @ColumnInfo(name = "gender")
    private int gender;

    /**
     * 生日
     */
    @ColumnInfo(name = "birthday")
    private String birthday;

    /**
     * 个人简介
     */
    @ColumnInfo(name = "bio")
    private String bio;

    /**
     * 通知开关 0-关闭 1-开启
     */
    @ColumnInfo(name = "notification_enabled")
    private int notificationEnabled;

    /**
     * 提醒开关 0-关闭 1-开启
     */
    @ColumnInfo(name = "reminder_enabled")
    private int reminderEnabled;

    /**
     * 预算提醒金额
     */
    @ColumnInfo(name = "budget_limit")
    private Double budgetLimit;

    /**
     * 是否登录 0-未登录 1-已登录
     */
    @ColumnInfo(name = "is_logged_in")
    private int isLoggedIn;

    /**
     * 登录时间
     */
    @ColumnInfo(name = "login_time")
    private String loginTime;



    /**
     * 是否删除 0-未删除 1-已删除
     */
    @ColumnInfo(name = "is_deleted")
    private int isDeleted;


    @ColumnInfo(name = "is_set_out")
    public String isSetOut;

    @ColumnInfo(name = "app_id")
    public String appId;

    @ColumnInfo(name = "is_update")
    public String isUpdate;

    @ColumnInfo(name = "create_time")
    public String createTime;

    @ColumnInfo(name = "update_time")
    public String updateTime;


    public UserEntity() {
    }




    @Ignore
    public UserEntity(String userId, String username, String password, String salt, String tel, String nickname, String email, String token, String avatar, int gender, String birthday, String bio, int notificationEnabled, int reminderEnabled, Double budgetLimit, int isLoggedIn, String loginTime, int isDeleted, String isSetOut, String appId, String isUpdate, String createTime, String updateTime) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.salt = salt;
        this.tel = tel;
        this.nickname = nickname;
        this.email = email;
        this.token = token;
        this.avatar = avatar;
        this.gender = gender;
        this.birthday = birthday;
        this.bio = bio;
        this.notificationEnabled = notificationEnabled;
        this.reminderEnabled = reminderEnabled;
        this.budgetLimit = budgetLimit;
        this.isLoggedIn = isLoggedIn;
        this.loginTime = loginTime;
        this.isDeleted = isDeleted;
        this.isSetOut = isSetOut;
        this.appId = appId;
        this.isUpdate = isUpdate;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }

    @Ignore
    public UserEntity(int id, String userId, String username, String password, String salt, String tel, String email, String token, String avatar, String isSetOut, String appId, String isUpdate, String createTime, String updateTime) {
        this.id = id;
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.salt = salt;
        this.tel = tel;
        this.email = email;
        this.token = token;
        this.avatar = avatar;
        this.isSetOut = isSetOut;
        this.appId = appId;
        this.isUpdate = isUpdate;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }


    public UserEntity(String userId, String userName, String userPwd, String s, String s1, String s2, String token, String s3, String number, String s4, String isUpdate, String time, String s5) {
        this.userId = userId;
        this.username = userName;
        this.password = userPwd;
        this.salt = s;
        this.tel = s1;
        this.email = s2;
        this.token = token;
        this.avatar = s3;
        this.isSetOut = number;
        this.appId = s4;
        this.isUpdate = isUpdate;
        this.createTime = time;
        this.updateTime = s5;

    }

    @Override
    public String toString() {
        return "UserEntity{" +
                "id=" + id +
                ", userId='" + userId + '\'' +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", salt='" + salt + '\'' +
                ", tel='" + tel + '\'' +
                ", nickname='" + nickname + '\'' +
                ", email='" + email + '\'' +
                ", token='" + token + '\'' +
                ", avatar='" + avatar + '\'' +
                ", gender=" + gender +
                ", birthday='" + birthday + '\'' +
                ", bio='" + bio + '\'' +
                ", notificationEnabled=" + notificationEnabled +
                ", reminderEnabled=" + reminderEnabled +
                ", budgetLimit=" + budgetLimit +
                ", isLoggedIn=" + isLoggedIn +
                ", loginTime='" + loginTime + '\'' +
                ", isDeleted=" + isDeleted +
                ", isSetOut='" + isSetOut + '\'' +
                ", appId='" + appId + '\'' +
                ", isUpdate='" + isUpdate + '\'' +
                ", createTime='" + createTime + '\'' +
                ", updateTime='" + updateTime + '\'' +
                '}';
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getSalt() {
        return salt;
    }

    public void setSalt(String salt) {
        this.salt = salt;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public int getGender() {
        return gender;
    }

    public void setGender(int gender) {
        this.gender = gender;
    }

    public String getBirthday() {
        return birthday;
    }

    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public int getNotificationEnabled() {
        return notificationEnabled;
    }

    public void setNotificationEnabled(int notificationEnabled) {
        this.notificationEnabled = notificationEnabled;
    }

    public int getReminderEnabled() {
        return reminderEnabled;
    }

    public void setReminderEnabled(int reminderEnabled) {
        this.reminderEnabled = reminderEnabled;
    }

    public Double getBudgetLimit() {
        return budgetLimit;
    }

    public void setBudgetLimit(Double budgetLimit) {
        this.budgetLimit = budgetLimit;
    }

    public int getIsLoggedIn() {
        return isLoggedIn;
    }

    public void setIsLoggedIn(int isLoggedIn) {
        this.isLoggedIn = isLoggedIn;
    }

    public String getLoginTime() {
        return loginTime;
    }

    public void setLoginTime(String loginTime) {
        this.loginTime = loginTime;
    }

    public int getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(int isDeleted) {
        this.isDeleted = isDeleted;
    }

    public String getIsSetOut() {
        return isSetOut;
    }

    public void setIsSetOut(String isSetOut) {
        this.isSetOut = isSetOut;
    }

    public String getAppId() {
        return appId;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public String getIsUpdate() {
        return isUpdate;
    }

    public void setIsUpdate(String isUpdate) {
        this.isUpdate = isUpdate;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }
}

