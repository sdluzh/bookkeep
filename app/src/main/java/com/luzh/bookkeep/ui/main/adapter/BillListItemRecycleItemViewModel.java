package com.luzh.bookkeep.ui.main.adapter;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;

import com.luzh.bookkeep.entity.BillClassTypeEntity;
import com.luzh.bookkeep.entity.BillListEntity;
import com.luzh.bookkeep.ui.main.fragment.BillListFragmentViewModel;

import me.luzh.mvvmhabit.base.MultiItemViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;
import me.luzh.mvvmhabit.utils.StringUtils;
import me.luzh.mvvmhabit.utils.ToastUtils;


/**
 * Create Author：goldze
 * Create Date：2019/01/25
 * Description：
 */

public class BillListItemRecycleItemViewModel extends MultiItemViewModel<BillListFragmentViewModel> {
//    public ObservableField<BillListEntity.BillListBean> billListBean = new ObservableField<>();
    public ObservableField<String> billMoney = new ObservableField<>("");

    public ObservableField<String> distance = new ObservableField<>("");
    public ObservableField<String> imgBillPhotoUrl = new ObservableField<>("");
    public ObservableField<String> billTime = new ObservableField<>("");
    public ObservableField<String> billNote = new ObservableField<>("");
    public ObservableField<String> accountName = new ObservableField<>("");
    public ObservableField<BillClassTypeEntity> billClassTypeEntityObservableField = new ObservableField<>();
//    public ObservableField<Integer> billTypeId = new ObservableField<>(0);
    private BillListEntity billListEntity;
    // 添加账单类型字段用于颜色判断
    public int billTypeId = 0;
    public BillListItemRecycleItemViewModel(@NonNull BillListFragmentViewModel viewModel) {
        super(viewModel);

    }

    //条目的点击事件
    public BindingCommand itemClick = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            if (billListEntity != null) {
                // 编辑
                editBill();
            }
        }
    });

    public BindingCommand imgOnClick = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            //imgBillPhotoUrl 不是空的点击就可以弹窗查看照片
            if (!StringUtils.isEmpty(imgBillPhotoUrl.get())) {
                viewModel.showImagePreview(imgBillPhotoUrl.get());
            }
        }
    });
    /**
     * 设置账单实体
     */
    public void setBillListEntity(BillListEntity entity) {
        this.billListEntity = entity;
    }

    /**
     * 获取账单实体
     */
    public BillListEntity getBillListEntity() {
        return billListEntity;
    }



    /**
     * 长按事件 - 显示编辑菜单
     */
    public BindingCommand itemLongClick = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            if (billListEntity != null) {
                showEditMenu();
            }
        }
    });

    /**
     * 显示编辑菜单
     */
    private void showEditMenu() {
        new androidx.appcompat.app.AlertDialog.Builder(viewModel.mContext)
                .setTitle("选择操作")
                .setItems(new String[]{"编辑", "删除"}, (dialog, which) -> {
                    if (which == 0) {
                        // 编辑
                        editBill();
                    } else {
                        // 删除
                        deleteBill();
                    }
                })
                .setNegativeButton("取消", null)
                .show();
    }

    /**
     * 编辑账单
     */
    private void editBill() {
        if (billListEntity != null) {
            viewModel.editActivity(billListEntity);
        }
    }

    /**
     * 删除账单
     */
    private void deleteBill() {
        if (billListEntity != null) {
            new androidx.appcompat.app.AlertDialog.Builder(viewModel.mContext)
                    .setTitle("删除账单")
                    .setMessage("确定要删除这笔账单吗？此操作不可恢复！")
                    .setPositiveButton("删除", (dialog, which) -> {
                        viewModel.deleteBill(billListEntity);
                    })
                    .setNegativeButton("取消", null)
                    .show();
        }
    }


}
