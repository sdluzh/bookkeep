package com.luzh.bookkeep.ui.mi.classmamagent.edit;

import android.app.Application;
import android.text.TextUtils;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;

import com.luzh.bookkeep.data.db.BillRepository;
import com.luzh.bookkeep.entity.BillClassTypeEntity;

import java.text.SimpleDateFormat;
import java.util.Date;

import me.luzh.mvvmhabit.base.BaseModel;
import me.luzh.mvvmhabit.base.BaseViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;
import me.luzh.mvvmhabit.bus.event.SingleLiveEvent;

public class CategoryEditViewModel extends BaseViewModel {

    private BillRepository billRepository;

    public ObservableField<String> categoryName = new ObservableField<>("");
    public ObservableField<String> categoryIcon = new ObservableField<>("");
    public ObservableField<String> saveButtonText = new ObservableField<>("保存");

    public SingleLiveEvent<String> toastEvent = new SingleLiveEvent<>();

    private int operationType = BillClassTypeEntity.TYPE_EXPENSE;
    private BillClassTypeEntity editCategory;
    private boolean isEditMode = false;

    public boolean isEditMode() {
        return isEditMode;
    }

    public CategoryEditViewModel(@NonNull Application application) {
        super(application);
    }

    public CategoryEditViewModel(@NonNull Application application, BaseModel model) {
        super(application, model);
        billRepository = new BillRepository(getApplication());
    }

    public void setOperationType(int type) {
        this.operationType = type;
    }

    public void setCategoryData(BillClassTypeEntity category) {
        this.editCategory = category;
        this.categoryName.set(category.billName);
        this.categoryIcon.set(category.billIcon);
        this.saveButtonText.set("更新");
        this.isEditMode = true;
    }

    public BindingCommand backOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            finish();
        }
    });

    public BindingCommand completeOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            saveOrUpdateCategory();
        }
    });

    public BindingCommand deleteOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            if (isEditMode && editCategory != null) {
                billRepository.deleteCategory(editCategory);
                toastEvent.setValue("删除成功");
                finish();
            }
        }
    });

    public BindingCommand addClassOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
        }
    });

    private void saveOrUpdateCategory() {
        String name = categoryName.get();
        String icon = categoryIcon.get();

        if (TextUtils.isEmpty(name)) {
            toastEvent.setValue("请输入分类名称");
            return;
        }

        if (TextUtils.isEmpty(icon)) {
            icon = "Fu_app_icon_default.png";
        }

        String time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        String userId = billRepository.getCurrentUserId();

        if (editCategory != null) {
            editCategory.billName = name;
            editCategory.billIcon = icon;
            editCategory.updateTime = time;
            billRepository.updateCategory(editCategory);
            toastEvent.setValue("更新成功");
        } else {
            BillClassTypeEntity newCategory = new BillClassTypeEntity();
            newCategory.billName = name;
            newCategory.billIcon = icon;
            newCategory.billClassName = "默认分类";
            newCategory.billClassType = operationType == BillClassTypeEntity.TYPE_EXPENSE ? "支出" : "收入";
            newCategory.soft = 0;
            newCategory.userId = userId;
            newCategory.createTime = time;
            newCategory.updateTime = time;
            newCategory.isUptade = "0";
            billRepository.addCategory(newCategory);
            toastEvent.setValue("添加成功");
        }

        finish();
    }
}
