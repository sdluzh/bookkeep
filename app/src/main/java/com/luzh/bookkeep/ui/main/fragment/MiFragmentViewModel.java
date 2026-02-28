package com.luzh.bookkeep.ui.main.fragment;

import android.app.Application;

import androidx.annotation.NonNull;


import com.luzh.bookkeep.data.DemoRepository;
import com.luzh.bookkeep.ui.login.LoginActivity;
import com.luzh.bookkeep.ui.mi.classmamagent.ClassManagementActivity;

import me.luzh.mvvmhabit.base.BaseViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;

public class MiFragmentViewModel extends BaseViewModel<DemoRepository> {
    public MiFragmentViewModel(@NonNull Application application) {
        super(application);
    }

    public MiFragmentViewModel(@NonNull Application application, DemoRepository model) {
        super(application, model);
    }

    public BindingCommand gobackCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            model.saveToken("");
            startActivity(LoginActivity.class);
            finish();
        }
    });

    //跳转到分类
    public BindingCommand cattegoryOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            startActivity(ClassManagementActivity.class);
        }
    });


}
