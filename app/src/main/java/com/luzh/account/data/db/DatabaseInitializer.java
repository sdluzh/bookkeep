package com.luzh.account.data.db;

import com.luzh.account.entity.BillClassEntity;
import com.luzh.account.entity.BillTypeEntity;
import com.luzh.account.entity.ClassTypeEntity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DatabaseInitializer {
    public static void initDatabase(AppDatabase database) {
        // 检查是否已有数据
        if (database.billClassDao().getAllBillClasses().size() == 0) {
            // 添加初始分类数据
            insertBillClassData(database);
        }

        if (database.billTypeDao().getAllBillTypes().size() == 0) {
            // 添加账单类型数据
            insertBillTypeData(database);
        }

        if (database.classTypeDao().getAllClassTypes().size() == 0) {
            // 添加分类类型数据
            insertClassTypeData(database);
        }
    }

    private static void insertBillClassData(AppDatabase database) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        String datetime = sdf.format(new Date());

        // 插入账单分类数据
        List<BillClassEntity> billClasses = new ArrayList<>();

        // 餐饮类支出
        billClasses.add(new BillClassEntity(1, "伙食费", "icon_class_huoshi.png", 1, 1, 1, datetime, datetime));
        billClasses.add(new BillClassEntity(2, "早餐", "icon_class_zaocan.png", 1, 1, 2, datetime, datetime));
        billClasses.add(new BillClassEntity(3, "午餐", "icon_class_wucan.png", 1, 1, 3, datetime, datetime));
        // ... 继续添加其他分类数据

        // 收入类
        billClasses.add(new BillClassEntity(86, "加班", "icon_class_jiaban.png", 2, 10, 1, datetime, datetime));
        billClasses.add(new BillClassEntity(87, "利息", "icon_class_lixi.png", 2, 10, 2, datetime, datetime));
        billClasses.add(new BillClassEntity(88, "工资", "icon_class_gongzi.png", 2, 10, 3, datetime, datetime));
        // ... 继续添加其他收入分类

        // 转账类
        billClasses.add(new BillClassEntity(104, "现金", "icon_class_xianjin.png", 3, 11, 1, datetime, datetime));
        billClasses.add(new BillClassEntity(105, "银行卡", "icon_class_yinhangka.png", 3, 12, 1, datetime, datetime));
        // ... 继续添加其他转账分类

        database.billClassDao().insert(billClasses.toArray(new BillClassEntity[0]));
    }

    private static void insertBillTypeData(AppDatabase database) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        String datetime = sdf.format(new Date());

        List<BillTypeEntity> billTypes = new ArrayList<>();
        billTypes.add(new BillTypeEntity(1, "支出", "0", datetime, datetime));
        billTypes.add(new BillTypeEntity(2, "收入", "0", datetime, datetime));
        billTypes.add(new BillTypeEntity(3, "转账", "0", datetime, datetime));

        database.billTypeDao().insert(billTypes.toArray(new BillTypeEntity[0]));
    }

    private static void insertClassTypeData(AppDatabase database) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        String datetime = sdf.format(new Date());

        List<ClassTypeEntity> classTypes = new ArrayList<>();
        classTypes.add(new ClassTypeEntity(1, "餐饮", "0", datetime, datetime));
        classTypes.add(new ClassTypeEntity(2, "休闲", "0", datetime, datetime));
        classTypes.add(new ClassTypeEntity(3, "居家", "0", datetime, datetime));
        // ... 继续添加其他分类类型

        database.classTypeDao().insert(classTypes.toArray(new ClassTypeEntity[0]));
    }
}

