package com.luzh.bookkeep.ui.main;

import android.app.Application;
import android.util.Log;

import androidx.annotation.NonNull;


import com.luzh.bookkeep.utils.PublicParms;

import me.luzh.mvvmhabit.base.BaseModel;
import me.luzh.mvvmhabit.base.BaseViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;

public class MainViewModel extends BaseViewModel {
    public MainViewModel(@NonNull Application application) {
        super(application);
    }

    public MainViewModel(@NonNull Application application, BaseModel model) {
        super(application, model);
    }

}
