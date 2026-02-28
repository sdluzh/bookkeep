package com.luzh.bookkeep.data.db;

import com.luzh.bookkeep.entity.BillClassTypeEntity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DatabaseInitializer {
    public static void initDatabase(AppDatabase database) {
        // 检查是否已有数据
        if (database.billClassTypeDao().getAllBillClassTypes().size() == 0) {
            // 添加初始分类数据
            insertBillClassData(database);
        }



//        if (database.billClassTypeDao().getAllBillClassTypes().size() == 0) {
//            // 添加分类类型数据
//            insertClassTypeData(database);
//        }
    }

    private static void insertBillClassData(AppDatabase database) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        String datetime = sdf.format(new Date());

        // 插入账单分类数据
        List<BillClassTypeEntity> billClasses = new ArrayList<>();


        // 餐饮类支出

        billClasses.add(new BillClassTypeEntity(1, 0, "伙食费", "icon_class_huoshi.png", "餐饮", "", "支出" , 1,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(2, 0, "早餐", "icon_class_zaocan.png", "餐饮", "", "支出" , 2,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(3, 0, "午餐", "icon_class_wucan.png", "餐饮", "", "支出" , 3,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(4, 0, "晚餐", "icon_class_wancan.png", "餐饮", "", "支出" , 4,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(5, 0, "水果", "icon_class_shuiguo.png", "餐饮", "", "支出" , 5,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(6, 0, "零食", "icon_class_lingshi.png", "餐饮", "", "支出" , 6,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(7, 0, "买菜", "icon_class_maicai.png", "餐饮", "", "支出" , 7,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(8, 0, "柴米油盐", "icon_class_caimiyouyan.png", "餐饮", "", "支出" , 8,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(9, 0, "酒水", "icon_class_jiushui.png", "餐饮", "", "支出" , 9,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(10, 0, "饮料", "icon_class_yinliao.png","餐饮", "", "支出" , 10,"","","0",datetime,datetime));

        billClasses.add(new BillClassTypeEntity(11, 0, "房租", "icon_class_fangzu.png", "居家", "","支出", 1, "","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(12, 0, "物业费", "icon_class_wuye.png", "居家", "","支出", 2, "","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(13, 0, "电费", "icon_class_dianfei.png", "居家", "","支出", 3, "","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(14, 0, "水费", "icon_class_shuifei.png", "居家", "","支出", 4, "","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(15, 0, "燃气费", "icon_class_ranqi.png", "居家", "","支出", 5, "","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(16, 0, "电视", "icon_class_dianshi.png", "居家", "","支出", 6, "","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(17, 0, "维修", "icon_class_weixiu.png", "居家", "","支出", 9, "","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(18, 0, "快递", "icon_class_kuaidi.png", "居家", "","支出", 10,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(19, 0, "车贷", "icon_class_chedai.png", "居家", "","支出", 11,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(20, 0, "房贷", "icon_class_fangdai.png", "居家", "","支出", 12,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(21, 0, "保险", "icon_class_baoxian.png", "居家", "","支出", 13,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(22, 0, "汽车首付", "icon_class_qichesf.png", "居家", "","支出", 14,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(23, 0, "购房首付", "icon_class_goufangsf.png", "居家", "","支出", 15,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(24, 0, "投资亏损", "icon_class_touzikuisun.png", "居家", "","支出", 16,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(25, 0, "房屋装修", "icon_class_fagnwuzx.png", "居家", "","支出", 17,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(26, 0, "房屋装饰", "icon_class_fangwuzs.png", "居家", "","支出", 18,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(27, 0, "家电家具", "icon_class_jiadianjj.png", "居家", "","支出", 19,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(28, 0, "手机话费", "icon_class_shoujihf.png", "居家", "","支出", 7, "","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(29, 0, "网费", "icon_class_wangfei.png", "居家", "","支出", 8, "","","0",datetime,datetime));

        billClasses.add(new BillClassTypeEntity(30, 0, "聚会", "icon_class_juhui.png", "休闲", "","支出", 1,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(31, 0, "K歌", "icon_class_kge.png", "休闲", "","支出", 2,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(32, 0, "彩票", "icon_class_caipiao.png", "休闲", "","支出", 3,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(33, 0, "棋牌", "icon_class_qipai.png", "休闲", "","支出", 4,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(34, 0, "电影", "icon_class_dianying.png", "休闲", "","支出", 5,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(35, 0, "演唱会", "icon_class_yanchanghui.png", "休闲", "","支出", 6,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(36, 0,"洗浴", "icon_class_xiyu.png", "休闲", "","支出", 7,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(37, 0,"其他娱乐", "icon_class_qitayl.png", "休闲", "","支出", 8,"","","0",datetime,datetime));

        billClasses.add(new BillClassTypeEntity(38, 0, "红包", "icon_class_hongbao.png", "人情", "","支出", 1,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(39, 0, "白事", "icon_class_baishi.png", "人情", "","支出", 2,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(40, 0, "升学", "icon_class_shengxue.png", "人情", "","支出", 3,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(41, 0, "满月", "icon_class_manyue.png", "人情", "","支出", 4,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(42, 0, "寿辰", "icon_class_shouchen.png", "人情", "","支出", 5,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(43, 0, "婚嫁", "icon_class_hunjia.png", "人情", "","支出", 6,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(44, 0, "升迁", "icon_class_shengqian.png", "人情", "","支出", 7,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(45, 0, "请客", "icon_class_qingke.png", "人情", "","支出", 8,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(46, 0, "孝敬长辈", "icon_class_xiaojingzb.png", "人情", "","支出", 9,"","","0",datetime,datetime));

        billClasses.add(new BillClassTypeEntity(47, 0, "宝宝用品", "icon_class_babyyp.png", "宝宝", "","支出", 1,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(48, 0, "宝宝教育", "icon_class_babyjy.png", "宝宝", "","支出", 2,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(49, 0, "宝宝食品", "icon_class_babysp.png", "宝宝", "","支出", 3,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(50, 0, "宝宝玩具", "icon_class_babywj.png", "宝宝", "","支出", 4,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(51, 0, "医疗护理", "icon_class_babyhl.png", "宝宝", "","支出", 5,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(77, 0, "学费", "icon_class_xuefei.png", "宝宝", "","支出", 6,"","","0",datetime,datetime));


        billClasses.add(new BillClassTypeEntity(52, 0, "餐饮费", "icon_class_canyinfei.png", "旅游", "","支出", 1,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(53, 0, "交通费", "icon_class_jiaotongfei.png", "旅游", "","支出", 2,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(54, 0, "住宿费", "icon_class_zhusufei.png", "旅游", "","支出", 3,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(55, 0, "其他消费", "icon_class_qitaxiaofei.png", "旅游", "","支出", 4,"","","0",datetime,datetime));

        billClasses.add(new BillClassTypeEntity(56, 0, "公交地铁", "icon_class_gonggongjt.png", "交通", "","支出", 1,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(57, 0, "保养", "icon_class_baoyang.png", "交通", "","支出", 2,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(58, 0, "保险", "icon_class_baoxian.png", "交通", "","支出", 3,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(59, 0, "违章罚款", "icon_class_weizhangfk.png", "交通", "","支出", 4,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(60, 0, "停车", "icon_class_tingche.png", "交通", "","支出", 5,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(61, 0, "维修", "icon_class_wx.png", "交通", "","支出", 6,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(62, 0, "加油", "icon_class_jiayou.png", "交通", "","支出", 7,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(63, 0, "租车", "icon_class_zuche.png", "交通", "","支出", 8,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(64, 0, "飞机", "icon_class_feiji.png", "交通", "","支出", 9,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(65, 0, "火车", "icon_class_huoche.png", "交通", "","支出", 10,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(66, 0, "打车", "icon_class_dache.png", "交通", "","支出", 11,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(67, 0, "充电", "icon_class_chongdian.png", "交通", "","支出", 12,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(68, 0, "单车", "icon_class_danche.png", "交通", "","支出", 13,"","","0",datetime,datetime));

        billClasses.add(new BillClassTypeEntity(69, 0, "日常用品", "icon_class_richangyp.png", "购物", "","支出", 1,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(70, 0, "电子数码", "icon_class_dianzism.png", "购物", "","支出", 2,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(71, 0, "美妆护肤", "icon_class_meizhuanghf.png", "购物", "","支出", 3,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(72, 0, "衣裤鞋帽", "icon_class_yimaoxm.png", "购物", "","支出", 4,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(73, 0, "超市购物", "icon_class_chaoshigw.png", "购物", "","支出", 5,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(74, 0, "网购", "icon_class_wanggou.png", "购物", "","支出", 6,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(75, 0, "洗护", "icon_class_xifu.png", "购物", "","支出", 7,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(76, 0, "宠物用品", "icon_class_chongwu.png", "购物", "","支出", 8,"","","0",datetime,datetime));

        billClasses.add(new BillClassTypeEntity(82, 0, "治疗费", "icon_class_zhiliaofei.png", "医疗", "","支出", 1,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(78, 0, "药品费", "icon_class_yaopinfei.png", "医疗", "","支出", 2,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(79, 0, "住院费", "icon_class_zhuyuanfei.png", "医疗", "","支出", 3,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(80, 0, "护理费", "icon_class_hulifei.png", "医疗", "","支出", 4,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(81, 0, "门诊", "icon_class_menzhen.png", "医疗", "","支出", 5,"","","0",datetime,datetime));

        billClasses.add(new BillClassTypeEntity(83, 0, "烂账", "icon_class_lanzhang.png", "其他", "","支出", 1,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(84, 0, "遗失", "icon_class_yishi.png", "其他", "","支出", 2,"","","0",datetime,datetime));
        billClasses.add(new BillClassTypeEntity(85, 0, "其他", "icon_class_qita.png", "其他", "","支出", 3,"","","0",datetime,datetime));



        // ... 继续添加其他分类数据

        // 收入类
        billClasses.add(new BillClassTypeEntity(86,0, "加班", "icon_class_jiaban.png", "工资","", "收入", 1,"","","0", datetime, datetime));
        billClasses.add(new BillClassTypeEntity(87,0, "利息", "icon_class_lixi.png", "工资","", "收入", 2,"","","0", datetime, datetime));
        billClasses.add(new BillClassTypeEntity(88,0, "工资", "icon_class_gongzi.png", "工资","", "收入", 3,"","","0", datetime, datetime));
        billClasses.add(new BillClassTypeEntity(89,0, "兼职", "icon_class_jianzhi.png", "工资","", "收入", 4,"","","0", datetime, datetime));
        billClasses.add(new BillClassTypeEntity(90,0, "理财", "icon_class_licai.png", "工资","", "收入", 5,"","","0", datetime, datetime));
        billClasses.add(new BillClassTypeEntity(91,0, "奖金", "icon_class_jiangjin.png", "工资","", "收入", 6,"","","0", datetime, datetime));

        billClasses.add(new BillClassTypeEntity(92,0, "红包", "icon_class_hongbao.png", "人情","", "收入", 1,"","","0", datetime, datetime));
        billClasses.add(new BillClassTypeEntity(93,0, "白事", "icon_class_baishi.png", "人情","", "收入", 2,"","","0", datetime, datetime));
        billClasses.add(new BillClassTypeEntity(94,0, "升学", "icon_class_shengxue.png", "人情","", "收入", 3,"","","0", datetime, datetime));
        billClasses.add(new BillClassTypeEntity(95,0, "满月", "icon_class_manyue.png", "人情","", "收入", 4,"","","0", datetime, datetime));
        billClasses.add(new BillClassTypeEntity(96,0, "寿辰", "icon_class_shouchen.png", "人情","", "收入", 5,"","","0", datetime, datetime));
        billClasses.add(new BillClassTypeEntity(97,0, "婚嫁", "icon_class_hunjia.png", "人情","", "收入", 6,"","","0", datetime, datetime));
        billClasses.add(new BillClassTypeEntity(98,0, "升迁", "icon_class_shengqian.png", "人情","", "收入", 7,"","","0", datetime, datetime));
        billClasses.add(new BillClassTypeEntity(99,0, "礼金收入", "icon_class_lijinsr.png", "人情","", "收入", 8,"","","0", datetime, datetime));

        billClasses.add(new BillClassTypeEntity(100,0, "中奖", "icon_class_zhongjiang.png", "其他","", "收入", 1,"","","0", datetime, datetime));
        billClasses.add(new BillClassTypeEntity(101,0, "经营", "icon_class_jingying.png", "其他","", "收入", 2,"","","0", datetime, datetime));
        billClasses.add(new BillClassTypeEntity(102,0, "意外", "icon_class_yiwai.png", "其他","", "收入", 3,"","","0", datetime, datetime));
        billClasses.add(new BillClassTypeEntity(103,0, "其他", "icon_class_qita.png", "其他","", "收入", 4,"","","0", datetime, datetime));

        database.billClassTypeDao().insert(billClasses.toArray(new BillClassTypeEntity[0]));
    }

//    private static void insertClassTypeData(AppDatabase database) {
//        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
//        String datetime = sdf.format(new Date());
//
//        List<BillBookEntity> classTypes = new ArrayList<>();
//        classTypes.add(new BillBookEntity(1, 0, "0", datetime, datetime));
//        classTypes.add(new BillBookEntity(2, "休闲", "0", datetime, datetime));
//        classTypes.add(new BillBookEntity(3, "居家", "0", datetime, datetime));
//
//        database.classTypeDao().insert(classTypes.toArray(new BillClassTypeEntity[0]));
//    }
}

