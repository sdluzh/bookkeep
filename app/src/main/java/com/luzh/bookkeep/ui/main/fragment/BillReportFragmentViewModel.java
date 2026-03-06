package com.luzh.bookkeep.ui.main.fragment;

import static com.luzh.bookkeep.entity.BillClassTypeEntity.TYPE_EXPENSE;
import static com.luzh.bookkeep.entity.BillClassTypeEntity.TYPE_INCOME;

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
import com.luzh.bookkeep.data.db.BillRepository;
import com.luzh.bookkeep.entity.BillListEntity;
import com.luzh.bookkeep.utils.DateUtils;


import java.math.BigDecimal;
import java.text.DecimalFormat;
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

    public Context mContext;
    private BillRepository billRepository;

    private DecimalFormat decimalFormat = new DecimalFormat("0.00");

    // 统计数据
    public ObservableField<String> totalIncome = new ObservableField<>("¥0.00");
    public ObservableField<String> totalExpense = new ObservableField<>("¥0.00");
    public ObservableField<String> balance = new ObservableField<>("¥0.00");

    // 图表数据
    public SingleLiveEvent<LineData> lineChartData = new SingleLiveEvent<>();
    public SingleLiveEvent<PieData> pieChartData = new SingleLiveEvent<>();
    
    // X 轴日期标签
    public SingleLiveEvent<List<String>> xAxisLabels = new SingleLiveEvent<>();

    // 是否正在加载
    public ObservableField<Boolean> isLoading = new ObservableField<>(false);

    // 时间筛选类型常量
    public static final int TIME_FILTER_LAST_7_DAYS = 1;
    public static final int TIME_FILTER_LAST_30_DAYS = 2;
    public static final int TIME_FILTER_LAST_3_MONTHS = 3;
    public static final int TIME_FILTER_LAST_1_YEAR = 4;

    // 当前时间筛选类型
    public ObservableField<Integer> timeFilterType = new ObservableField<>(TIME_FILTER_LAST_7_DAYS);

    // 账单类型筛选（支出/收入）
    public ObservableField<Integer> billTypeFilter = new ObservableField<>(TYPE_EXPENSE);


    public void initContext(Context context) {
        this.mContext = context;
    }


    public BillReportFragmentViewModel(@NonNull Application application) {
        super(application);
        billRepository = new BillRepository(application);
    }
    public BillReportFragmentViewModel(@NonNull Application application, DemoRepository model) {
        super(application, model);
        billRepository = new BillRepository(application);
    }

    /**
     * 初始化数据
     */
    public void initData() {
        loadStatisticsData();
    }

    /**
     * 加载统计数据
     */
    public void loadStatisticsData() {
        isLoading.set(true);

        try {
            List<BillListEntity> allBills = billRepository.getBills();
            List<BillListEntity> filteredBills = filterBillsByTime(allBills);

            Log.d("BillReport", "所有账单：" + allBills.size());
            Log.d("BillReport", "筛选后的账单：" + filteredBills.size());

            calculateTotalStatistics(filteredBills);
            generateLineChartData(filteredBills);
            generatePieChartData(filteredBills);

            isLoading.set(false);
            

        } catch (Exception e) {
            e.printStackTrace();
            isLoading.set(false);
            Log.e("BillReport", "加载数据失败：" + e.getMessage());
            

        }
    }

    /**
     * 根据时间筛选账单
     */
    /**
     * 根据时间筛选账单
     */
    private List<BillListEntity> filterBillsByTime(List<BillListEntity> bills) {
        List<BillListEntity> filtered = new ArrayList<>();
        Date now = new Date();
        Calendar calendar = Calendar.getInstance();

        Date startDate = null;

        switch (timeFilterType.get()) {
            case TIME_FILTER_LAST_7_DAYS:
                calendar.setTime(now);
                calendar.add(Calendar.DAY_OF_YEAR, -7);
                startDate = calendar.getTime();
                break;
            case TIME_FILTER_LAST_30_DAYS:
                calendar.setTime(now);
                calendar.add(Calendar.DAY_OF_YEAR, -30);
                startDate = calendar.getTime();
                break;
            case TIME_FILTER_LAST_3_MONTHS:
                calendar.setTime(now);
                calendar.add(Calendar.MONTH, -3);
                startDate = calendar.getTime();
                break;
            case TIME_FILTER_LAST_1_YEAR:
                calendar.setTime(now);
                calendar.add(Calendar.YEAR, -1);
                startDate = calendar.getTime();
                break;
        }

        Log.d("BillReport", "筛选起始时间：" + startDate + ", 账单类型：" + billTypeFilter.get());

        for (BillListEntity bill : bills) {
            Log.d("BillReport", "处理账单时间：" + bill.billTime + ", 类型：" + bill.billTypeId);
            if (bill.billTime != null) {
                Date billDate = parseBillTime(bill.billTime);
                if (billDate != null) {
                    // 同时检查时间和类型
                    boolean timeMatch = !billDate.before(startDate);
                    boolean typeMatch = (billTypeFilter.get() == 0) ||
                            (getBillCategoryById(bill.billTypeId) == billTypeFilter.get());

                    if (timeMatch && typeMatch) {
                        filtered.add(bill);
                        Log.d("BillReport", "✓ 匹配账单：" + bill.billTime);
                    }
                }
            }
        }

        return filtered;
    }

    /**
     * 解析账单时间，支持多种格式
     */
    private Date parseBillTime(String timeStr) {
        if (timeStr == null || timeStr.isEmpty()) {
            return null;
        }

        // 尝试不同的时间格式
        String[] formats = {
                "yyyy-MM-dd HH:mm:ss",
                "yyyy-MM-dd HH:mm",
                "yyyy-MM-dd"
        };

        for (String formatStr : formats) {
            try {
                SimpleDateFormat format = new SimpleDateFormat(formatStr);
                Date date = format.parse(timeStr);
                Log.d("BillReport", "成功解析时间: " + timeStr + " -> " + date + " (格式：" + formatStr + ")");
                return date;
            } catch (Exception e) {
                // 继续尝试下一个格式
            }
        }

        Log.w("BillReport", "无法解析时间格式: " + timeStr);
        return null;
    }

    /**
     * 计算总统计数据
     */
    private void calculateTotalStatistics(List<BillListEntity> bills) {
        double income = 0.0;
        double expense = 0.0;

        for (BillListEntity bill : bills) {
            if (getBillCategoryById(bill.billTypeId) == 2) { // 收入
                income += bill.billMoney;
            } else if (getBillCategoryById(bill.billTypeId) == 1) { // 支出
                expense += bill.billMoney;
            }
        }

        totalIncome.set("¥" + decimalFormat.format(income));
        totalExpense.set("¥" + decimalFormat.format(expense));
        balance.set("¥" + decimalFormat.format(income - expense));
    }

    /**
     * 生成折线图数据
     */
    private void generateLineChartData(List<BillListEntity> bills) {
        Map<String, Double> dailyIncome = new HashMap<>();
        Map<String, Double> dailyExpense = new HashMap<>();
        List<String> dateLabels = new ArrayList<>();

        SimpleDateFormat sdf = new SimpleDateFormat("MM-dd");


        // 按日期分组统计
        for (BillListEntity bill : bills) {
            if (bill.billTime != null) {
                Date billDate = parseBillTime(bill.billTime);
                if (billDate != null) {
                    String dateKey = sdf.format(billDate);
                    
                    if (!dailyIncome.containsKey(dateKey) && !dailyExpense.containsKey(dateKey)) {
                        dateLabels.add(dateKey);
                    }

                    if (getBillCategoryById(bill.billTypeId) == 2) { // 收入
                        dailyIncome.merge(dateKey, bill.billMoney, Double::sum);
                    } else if (getBillCategoryById(bill.billTypeId) == 1) { // 支出
                        dailyExpense.merge(dateKey, bill.billMoney, Double::sum);
                    }
                }
            }
        }

        // 对日期标签排序
        java.util.Collections.sort(dateLabels);

        // 转换为图表数据点
        List<Entry> incomeEntries = new ArrayList<>();
        List<Entry> expenseEntries = new ArrayList<>();

        for (int i = 0; i < dateLabels.size(); i++) {
            String date = dateLabels.get(i);
            Double incomeValue = dailyIncome.get(date);
            Double expenseValue = dailyExpense.get(date);
            
            if (incomeValue != null) {
                incomeEntries.add(new Entry(i, incomeValue.floatValue()));
            }
            if (expenseValue != null) {
                expenseEntries.add(new Entry(i, expenseValue.floatValue()));
            }
        }

        // 创建数据集
        LineDataSet incomeDataSet = new LineDataSet(incomeEntries, "收入");
        incomeDataSet.setColor(Color.parseColor("#4CAF50"));
        incomeDataSet.setCircleColor(Color.parseColor("#4CAF50"));
        incomeDataSet.setLineWidth(2f);
        incomeDataSet.setCircleRadius(4f);
        incomeDataSet.setDrawValues(true);
        incomeDataSet.setValueTextSize(10f);

        LineDataSet expenseDataSet = new LineDataSet(expenseEntries, "支出");
        expenseDataSet.setColor(Color.parseColor("#F44336"));
        expenseDataSet.setCircleColor(Color.parseColor("#F44336"));
        expenseDataSet.setLineWidth(2f);
        expenseDataSet.setCircleRadius(4f);
        expenseDataSet.setDrawValues(true);
        expenseDataSet.setValueTextSize(10f);

        List<ILineDataSet> dataSets = new ArrayList<>();
        dataSets.add(incomeDataSet);
        dataSets.add(expenseDataSet);

        LineData lineData = new LineData(dataSets);
        lineChartData.setValue(lineData);
        
        // 发送 X 轴标签
        xAxisLabels.setValue(dateLabels);
    }

    /**
     * 生成饼图数据
     */
    private void generatePieChartData(List<BillListEntity> bills) {
        Map<String, Double> categoryAmount = new HashMap<>();
        int filterType = billTypeFilter.get();

        Log.d("BillReport", "饼图筛选类型：" + filterType);

        // 根据选择的类型统计（支出或收入）
        for (BillListEntity bill : bills) {
            int billType = getBillCategoryById(bill.billTypeId);

            // 如果选择"全部"，统计所有类型；否则只统计选择的类型
            if (filterType == 0 || billType == filterType) {
                String category = getCategoryNameForPieChart(bill);
                categoryAmount.merge(category, bill.billMoney, Double::sum);
                Log.d("BillReport", "饼图添加数据 - 分类：" + category + ", 金额：" + bill.billMoney + ", 类型：" + billType);
            }
        }

        // 转换为饼图数据
        List<PieEntry> entries = new ArrayList<>();
        for (Map.Entry<String, Double> entry : categoryAmount.entrySet()) {
            entries.add(new PieEntry(entry.getValue().floatValue(), entry.getKey()));
        }

        if (entries.isEmpty()) {
            entries.add(new PieEntry(1f, "暂无数据"));
        }

        PieDataSet dataSet = new PieDataSet(entries, "");
        dataSet.setColors(getPieChartColors(bills));
        dataSet.setValueTextSize(12f);
        dataSet.setValueFormatter(new com.github.mikephil.charting.formatter.ValueFormatter() {
            @Override
            public String getFormattedValue(float value) {
                return decimalFormat.format(value);
            }
        });

        PieData pieData = new PieData(dataSet);
        pieChartData.setValue(pieData);
    }

    /**
     * 获取饼图的分类名称（用于区分不同分类）
     */
    private String getCategoryNameForPieChart(BillListEntity bill) {
        int billType = getBillCategoryById(bill.billTypeId);
        String typePrefix = (billType == TYPE_EXPENSE) ? "支出" : "收入";

        // 这里应该根据实际的分类 ID 来获取具体的分类名称
        // 暂时使用默认逻辑，你可以根据实际情况修改
        String categoryDetail = getCategoryDetailName(bill);

        return typePrefix + "-" + categoryDetail;
    }

    /**
     * 获取具体的分类名称（需要根据实际业务逻辑修改）
     */
    private String getCategoryDetailName(BillListEntity bill) {
        // 根据实际的分类 ID 获取分类名称
        // 这里需要你根据数据库中的分类表来查询
        try {
            // 假设你有获取分类名称的方法
            String categoryName = billRepository.getCategoryNameById(bill.billTypeId);
            if (categoryName != null && !categoryName.isEmpty()) {
                return categoryName;
            }
        } catch (Exception e) {
            Log.e("BillReport", "获取分类名称失败", e);
        }

        // 默认返回
        return "分类" + (bill.billTypeId % 10);
    }



    /**
     * 获取饼图颜色列表（根据数据类型）
     */
    private List<Integer> getPieChartColors(List<BillListEntity> bills) {
        List<Integer> colors = new ArrayList<>();
        int filterType = billTypeFilter.get();

        if (filterType == 0) {
            // 全部：使用对比明显的颜色区分支出和收入
            // 支出分类颜色（红色、橙色、紫色系）
            colors.add(Color.parseColor("#F44336")); // 鲜红色
            colors.add(Color.parseColor("#E91E63")); // 粉红色
            colors.add(Color.parseColor("#9C27B0")); // 紫色
            colors.add(Color.parseColor("#673AB7")); // 深紫色
            colors.add(Color.parseColor("#FF5722")); // 深橙色
            // 收入分类颜色（绿色、蓝色、青色系）
            colors.add(Color.parseColor("#4CAF50")); // 鲜绿色
            colors.add(Color.parseColor("#00BCD4")); // 青色
            colors.add(Color.parseColor("#03A9F4")); // 天蓝色
            colors.add(Color.parseColor("#2196F3")); // 蓝色
            colors.add(Color.parseColor("#3F51B5")); // 靛蓝色
        } else if (filterType == TYPE_EXPENSE) {
            // 只统计支出 - 使用丰富的暖色调
            colors.add(Color.parseColor("#F44336")); // 鲜红色
            colors.add(Color.parseColor("#E91E63")); // 粉红色
            colors.add(Color.parseColor("#9C27B0")); // 紫色
            colors.add(Color.parseColor("#673AB7")); // 深紫色
            colors.add(Color.parseColor("#FF5722")); // 深橙色
            colors.add(Color.parseColor("#FF9800")); // 橙色
            colors.add(Color.parseColor("#FFC107")); // 琥珀色
            colors.add(Color.parseColor("#FFEB3B")); // 黄色
            colors.add(Color.parseColor("#CDDC39")); // 黄绿色
            colors.add(Color.parseColor("#8BC34A")); // 浅绿色
        } else if (filterType == TYPE_INCOME) {
            // 只统计收入 - 使用丰富的冷色调
            colors.add(Color.parseColor("#4CAF50")); // 鲜绿色
            colors.add(Color.parseColor("#8BC34A")); // 浅绿色
            colors.add(Color.parseColor("#CDDC39")); // 黄绿色
            colors.add(Color.parseColor("#00BCD4")); // 青色
            colors.add(Color.parseColor("#03A9F4")); // 天蓝色
            colors.add(Color.parseColor("#2196F3")); // 蓝色
            colors.add(Color.parseColor("#3F51B5")); // 靛蓝色
            colors.add(Color.parseColor("#673AB7")); // 深紫色
            colors.add(Color.parseColor("#9C27B0")); // 紫色
            colors.add(Color.parseColor("#E91E63")); // 粉红色
        }

        return colors;
    }


    /**
     * 获取分类名称
     */
    private String getCategoryName(BillListEntity bill) {
        // 这里可以根据实际的分类 ID 来获取具体分类名称
        // 暂时使用默认分类
        return "支出分类";
    }


    private int getBillCategoryById(int billTypeId) {
        return billRepository.getCillClassTypeByTypeId(billTypeId);
    }

    /**
     * 获取分类颜色列表
     */
    private List<Integer> getCategoryColors() {
        List<Integer> colors = new ArrayList<>();
        colors.add(Color.parseColor("#FF6B6B"));
        colors.add(Color.parseColor("#4ECDC4"));
        colors.add(Color.parseColor("#45B7D1"));
        colors.add(Color.parseColor("#96CEB4"));
        colors.add(Color.parseColor("#FFEAA7"));
        colors.add(Color.parseColor("#DDA0DD"));
        colors.add(Color.parseColor("#FF8C00"));
        colors.add(Color.parseColor("#20B2AA"));
        colors.add(Color.parseColor("#D3D3D3"));
        return colors;
    }

    /**
     * 设置时间筛选类型
     */
    public void setTimeFilterType(int type) {
        this.timeFilterType.set(type);
        loadStatisticsData();
    }

    /**
     * 设置账单类型筛选
     */
    public void setBillTypeFilter(int type) {
        this.billTypeFilter.set(type);
        loadStatisticsData();
    }

    // 命令绑定
    public BindingCommand refreshCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            loadStatisticsData();
        }
    });




}
