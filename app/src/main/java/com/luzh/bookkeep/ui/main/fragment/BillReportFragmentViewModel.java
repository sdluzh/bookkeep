package com.luzh.bookkeep.ui.main.fragment;

import android.app.Application;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.utils.ColorTemplate;
import com.luzh.bookkeep.data.DemoRepository;
import com.luzh.bookkeep.utils.DateUtils;


import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import me.luzh.mvvmhabit.base.BaseViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;
import me.luzh.mvvmhabit.bus.event.SingleLiveEvent;

public class BillReportFragmentViewModel extends BaseViewModel<DemoRepository> {


    // 图表数据LiveData
    public SingleLiveEvent<LineData> lineChartData = new SingleLiveEvent<>();
    public SingleLiveEvent<PieData> pieChartData = new SingleLiveEvent<>();

    // 统计数据
    public ObservableField<String> totalIncome = new ObservableField<>("¥0.00");
    public ObservableField<String> totalExpense = new ObservableField<>("¥0.00");
    public ObservableField<String> balance = new ObservableField<>("¥0.00");
    public ObservableField<Integer> billCount = new ObservableField<>(0);

    // 操作状态
    public SingleLiveEvent<Integer> operationState = new SingleLiveEvent<>();
    public SingleLiveEvent<String> errorMessage = new SingleLiveEvent<>();

    // 是否正在加载
    public ObservableField<Boolean> isLoading = new ObservableField<>(false);

    // 时间筛选类型
    public ObservableField<Integer> timeFilterType = new ObservableField<>(1); // 1-最近7天, 2-最近30天, 3-最近3个月, 4-最近1年

    // 分类筛选
    public ObservableField<String> categoryFilter = new ObservableField<>("全部");

    // 时间筛选名称
    public ObservableField<String> timeFilterName = new ObservableField<>("最近7天");

    // 分类筛选名称
    public ObservableField<String> categoryFilterName = new ObservableField<>("全部");

    // 图表为空
    public ObservableField<Boolean> isChartEmpty = new ObservableField<>(false);

    // 时间筛选类型常量
    public static final int TIME_FILTER_LAST_7_DAYS = 1;
    public static final int TIME_FILTER_LAST_30_DAYS = 2;
    public static final int TIME_FILTER_LAST_3_MONTHS = 3;
    public static final int TIME_FILTER_LAST_1_YEAR = 4;

    // 分类常量
    public static final String CATEGORY_ALL = "全部";
    public static final String CATEGORY_FOOD = "餐饮";
    public static final String CATEGORY_TRANSPORT = "交通";
    public static final String CATEGORY_SHOPPING = "购物";
    public static final String CATEGORY_ENTERTAINMENT = "娱乐";
    public static final String CATEGORY_MEDICAL = "医疗";
    public static final String CATEGORY_EDUCATION = "教育";
    public static final String CATEGORY_HOUSING = "住房";
    public static final String CATEGORY_COMMUNICATION = "通讯";
    public static final String CATEGORY_OTHER = "其他";

    // 分类颜色
    private static final int[] CATEGORY_COLORS = {
            0xFFFF6B6B, // 餐饮
            0xFF4ECDC4, // 交通
            0xFF45B7D1, // 购物
            0xFF96CEB4, // 娱乐
            0xFFFFEAA7, // 医疗
            0xFFDDA0DD, // 教育
            0xFFFF8C00, // 住房
            0xFF20B2AA, // 通讯
            0xFFD3D3D3  // 其他
    };

    /**
     * 账类名称数组
     */
    private static final String[] CATEGORY_NAMES = {
            CATEGORY_ALL,
            CATEGORY_FOOD,
            CATEGORY_TRANSPORT,
            CATEGORY_SHOPPING,
            CATEGORY_ENTERTAINMENT,
            CATEGORY_MEDICAL,
            CATEGORY_EDUCATION,
            CATEGORY_HOUSING,
            CATEGORY_COMMUNICATION,
            CATEGORY_OTHER
    };

    /**
     * 财类名称到常量的映射
     */
    private static final Map<String, String> CATEGORY_TO_CONSTANT = new HashMap<>();

    static {
        CATEGORY_TO_CONSTANT.put(CATEGORY_ALL, CATEGORY_ALL);
        CATEGORY_TO_CONSTANT.put(CATEGORY_FOOD, "CATEGORY_FOOD");
        CATEGORY_TO_CONSTANT.put(CATEGORY_TRANSPORT, "CATEGORY_TRANSPORT");
        CATEGORY_TO_CONSTANT.put(CATEGORY_SHOPPING, "CATEGORY_SHOPPING");
        CATEGORY_TO_CONSTANT.put(CATEGORY_ENTERTAINMENT, "CATEGORY_ENTERTAINMENT");
        CATEGORY_TO_CONSTANT.put(CATEGORY_MEDICAL, "CATEGORY_MEDICAL");
        CATEGORY_TO_CONSTANT.put(CATEGORY_EDUCATION, "CATEGORY_EDUCATION");
        CATEGORY_TO_CONSTANT.put(CATEGORY_HOUSING, "CATEGORY_HOUSING");
        CATEGORY_TO_CONSTANT.put(CATEGORY_COMMUNICATION, "CATEGORY_COMMUNICATION");
        CATEGORY_TO_CONSTANT.put(CATEGORY_OTHER, "CATEGORY_OTHER");
    }

    /**
     * 财类常量到名称的映射
     */
    private static final Map<String, String> CONSTANT_TO_CATEGORY = new HashMap<>();

    static {
        CONSTANT_TO_CATEGORY.put(CATEGORY_ALL, CATEGORY_ALL);
        CONSTANT_TO_CATEGORY.put("CATEGORY_FOOD", CATEGORY_FOOD);
        CONSTANT_TO_CATEGORY.put("CATEGORY_TRANSPORT", CATEGORY_TRANSPORT);
        CONSTANT_TO_CATEGORY.put("CATEGORY_SHOPPING", CATEGORY_SHOPPING);
        CONSTANT_TO_CATEGORY.put("CATEGORY_ENTERTAINMENT", CATEGORY_ENTERTAINMENT);
        CONSTANT_TO_CATEGORY.put("CATEGORY_MEDICAL", CATEGORY_MEDICAL);
        CONSTANT_TO_CATEGORY.put("CATEGORY_EDUCATION", CATEGORY_EDUCATION);
        CONSTANT_TO_CATEGORY.put("CATEGORY_HOUSING", CATEGORY_HOUSING);
        CONSTANT_TO_CATEGORY.put("CATEGORY_COMMUNICATION", CATEGORY_COMMUNICATION);
        CONSTANT_TO_CATEGORY.put("CATEGORY_OTHER", CATEGORY_OTHER);
    }






    public ObservableField<String> billListDate =  new ObservableField<>("");//日期
    public ObservableField<String> billListExpense =  new ObservableField<>("0");//本月支出
    public ObservableField<String> billListIncome =  new ObservableField<>("0");//本月收入
    public ObservableField<String> billListBalance =  new ObservableField<>("0");//账户余额

    public Context mContext;

//    List<BillListEntity> billList = new ArrayList<>();

    public int dateInt = 0;
    public int monthInt = 1;
    public int yearInt = 1;




    public void initContext(Context context) {
        this.mContext = context;
    }


    public BillReportFragmentViewModel(@NonNull Application application) {
        super(application);
    }
    public BillReportFragmentViewModel(@NonNull Application application, DemoRepository model) {
        super(application, model);

    }

    public BindingCommand billListLeftCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {

        }
    });
    public BindingCommand billListRightCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {

        }
    });
    public BindingCommand billListDateCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {

        }
    });



    public String getDate(boolean isNext,int num){
        System.out.println("num:"+num);
        Date beginDayOfMonthNum = DateUtils.getBeginDayOfMonthNum(num);
        String dateString = DateUtils.formatDateString(beginDayOfMonthNum);
        String dateyyyy = DateUtils.formatDateyyyy(dateString);
        String dateMM = DateUtils.formatDateMM(dateString);
        String dateyyyymm = DateUtils.formatDateyyyymm2(dateString);
        billListDate.set(dateyyyymm);
        if(isNext) {
            yearInt = Integer.parseInt(dateyyyy);
            monthInt = Integer.parseInt(dateMM);
        }
        System.out.println("dateyyyymm:"+dateyyyymm);
        System.out.println("yearInt:"+yearInt);
        System.out.println("monthInt:"+monthInt);


        return dateyyyymm;
    }





}
