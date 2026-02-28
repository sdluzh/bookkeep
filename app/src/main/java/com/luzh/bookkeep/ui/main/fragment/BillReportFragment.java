package com.luzh.bookkeep.ui.main.fragment;

import static com.luzh.bookkeep.entity.BillClassTypeEntity.TYPE_EXPENSE;
import static com.luzh.bookkeep.entity.BillClassTypeEntity.TYPE_INCOME;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;

import androidx.annotation.Nullable;

import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.Description;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.google.android.material.tabs.TabLayout;
import com.luzh.bookkeep.BR;
import com.luzh.bookkeep.R;
import com.luzh.bookkeep.databinding.FragmentBillReportBinding;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import me.luzh.mvvmhabit.base.BaseFragment;

/**
 * Created by goldze on 2018/7/18.
 */

public class BillReportFragment extends BaseFragment<FragmentBillReportBinding,BillReportFragmentViewModel> {


    // 图表类型
    private static final int CHART_TYPE_LINE = 0;    // 折线图
    private static final int CHART_TYPE_PIE = 1;     // 饼图

    // 当前图表类型
    private int currentChartType = CHART_TYPE_LINE;
    // 当前时间周期
    private String currentPeriod = "month";
    // 当前账单类型
    private int currentBillType = TYPE_EXPENSE;

    // 折线图数据
    private List<Entry> incomeEntries = new ArrayList<>();
    private List<Entry> expenseEntries = new ArrayList<>();
    // 饼图数据
    private List<PieEntry> pieEntries = new ArrayList<>();

    @Override
    public int initContentView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return R.layout.fragment_bill_report;
    }

    @Override
    public int initVariableId() {
        return BR.viewModel;
    }


    @Override
    public void initData() {
        super.initData();
        viewModel.getDate(true,viewModel.dateInt);

//        // 基础设置
//        binding.lineChart.getDescription().setEnabled(false);  // 隐藏右下角描述
//        binding.lineChart.setTouchEnabled(true);              // 启用手势触摸
//        binding.lineChart.setDragEnabled(true);               // 启用拖动
//        binding.lineChart.setScaleEnabled(true);              // 启用缩放
//        binding.lineChart.setPinchZoom(false);                // 双指缩放设置
//        binding.lineChart.getAxisRight().setEnabled(false);   // 隐藏右侧Y轴
//
//
//        binding.barChart.getDescription().setEnabled(false);   // 隐藏右下角描述
//        binding.barChart.setTouchEnabled(true);               // 启用手势触摸
//        binding.barChart.setDragEnabled(true);                // 启用拖动
//        binding.barChart.setScaleEnabled(true);               // 启用缩放
//        binding.barChart.setPinchZoom(false);                 // 禁用双指缩放
//        binding.barChart.getAxisRight().setEnabled(false);    // 隐藏右侧Y轴
//
//
//        // 基础设置
//        binding.pieChart.getDescription().setEnabled(false);     // 隐藏右下角描述
//        binding.pieChart.setTouchEnabled(true);                 // 启用手势触摸
//        binding.pieChart.setDragDecelerationFrictionCoef(0.95f); // 设置摩擦系数
//        binding.pieChart.setDrawHoleEnabled(true);              // 启用中心孔
//        binding.pieChart.setHoleRadius(58f);                    // 设置孔半径
//        binding.pieChart.setTransparentCircleRadius(61f);       // 设置透明圆半径

//
//        viewModel.databaseClass(binding.lineChart);
//
//
//
////        viewModel.initLineChart(binding.lineChart);
//        viewModel.initBarChart(binding.barChart);
//        viewModel.initPieChart(binding.pieChart);

    }

    /**
     * 设置图表
     */
    private void setupCharts() {
        setupLineChart();
        setupPieChart();

        // 默认显示折线图
        showLineChart();
    }

    /**
     * 设置折线图
     */
    private void setupLineChart() {
        LineChart lineChart = binding.lineChart;

        // 启用描述
        Description description = new Description();
        description.setEnabled(false);
        lineChart.setDescription(description);

        // 启用手势
        lineChart.setTouchEnabled(true);
        lineChart.setDragEnabled(true);
        lineChart.setScaleEnabled(true);
        lineChart.setPinchZoom(true);

        // 设置图表边距
        lineChart.setExtraOffsets(10, 10, 10, 10);

        // 设置X轴
        XAxis xAxis = lineChart.getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawGridLines(false);
        xAxis.setGranularity(1f);
        xAxis.setValueFormatter(new ValueFormatter() {
            @Override
            public String getFormattedValue(float value) {
                return formatXAxisValue(value);
            }
        });

        // 设置Y轴（左侧）
        YAxis leftAxis = lineChart.getAxisLeft();
        leftAxis.setDrawGridLines(true);
        leftAxis.setGridColor(Color.parseColor("#eeeeee"));
        leftAxis.setValueFormatter(new ValueFormatter() {
            @Override
            public String getFormattedValue(float value) {
                return String.valueOf((int) value);
            }
        });

        // 禁用右侧Y轴
        YAxis rightAxis = lineChart.getAxisRight();
        rightAxis.setEnabled(false);

        // 设置图例
        Legend legend = lineChart.getLegend();
        legend.setHorizontalAlignment(Legend.LegendHorizontalAlignment.RIGHT);
        legend.setVerticalAlignment(Legend.LegendVerticalAlignment.TOP);
        legend.setOrientation(Legend.LegendOrientation.HORIZONTAL);
        legend.setDrawInside(false);
        legend.setForm(Legend.LegendForm.CIRCLE);
        legend.setTextSize(12f);
        legend.setXEntrySpace(10f);
    }

    /**
     * 设置饼图
     */
    private void setupPieChart() {
        PieChart pieChart = binding.pieChart;

        // 启用描述
        Description description = new Description();
        description.setEnabled(false);
        pieChart.setDescription(description);

        // 启用手势
        pieChart.setTouchEnabled(true);
//        pieChart.setDragEnabled(false);
//        pieChart.setScaleEnabled(false);
//        pieChart.setPinchZoom(false);
        pieChart.setDrawHoleEnabled(true);
        pieChart.setHoleColor(Color.WHITE);
        pieChart.setHoleRadius(40f);
        pieChart.setTransparentCircleRadius(45f);
        pieChart.setTransparentCircleColor(Color.WHITE);
        pieChart.setTransparentCircleAlpha(100);

        // 设置中心文字
        pieChart.setDrawCenterText(true);
        pieChart.setCenterText("分类占比");
        pieChart.setCenterTextSize(16f);
        pieChart.setCenterTextColor(Color.parseColor("#212121"));

        // 设置图例
        Legend legend = pieChart.getLegend();
        legend.setHorizontalAlignment(Legend.LegendHorizontalAlignment.RIGHT);
        legend.setVerticalAlignment(Legend.LegendVerticalAlignment.CENTER);
        legend.setOrientation(Legend.LegendOrientation.VERTICAL);
        legend.setDrawInside(false);
        legend.setForm(Legend.LegendForm.CIRCLE);
        legend.setTextSize(12f);
        legend.setXEntrySpace(10f);
        legend.setYEntrySpace(5f);
    }

    /**
     * 设置TabLayout
     */
    private void setupTabLayout() {
        TabLayout tabLayout = binding.tabLayout;

        // 添加Tab
        TabLayout.Tab lineChartTab = tabLayout.newTab();
        lineChartTab.setText("趋势图");
        tabLayout.addTab(lineChartTab);

        TabLayout.Tab pieChartTab = tabLayout.newTab();
        pieChartTab.setText("分类占比");
        tabLayout.addTab(pieChartTab);

        // 设置Tab选择监听
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                int position = tab.getPosition();
                if (position == 0) {
                    showLineChart();
                } else {
                    showPieChart();
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
            }
        });
    }

    /**
     * 设置时间周期选择器
     */
    private void setupSpinners() {
        // 设置时间周期Spinner
        String[] periods = getResources().getStringArray(R.array.chart_period_array);
        ArrayAdapter<String> periodAdapter = new ArrayAdapter<>(getContext(),
                android.R.layout.simple_spinner_item, periods);
        periodAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerPeriod.setAdapter(periodAdapter);
        binding.spinnerPeriod.setSelection(1); // 默认选择"月"

        binding.spinnerPeriod.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String[] periods = getResources().getStringArray(R.array.chart_period_array);
                currentPeriod = getPeriodValue(periods[position]);
                loadData();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        // 设置账单类型Spinner
        String[] billTypes = {"支出", "收入"};
        ArrayAdapter<String> typeAdapter = new ArrayAdapter<>(getContext(),
                android.R.layout.simple_spinner_item, billTypes);
        typeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerType.setAdapter(typeAdapter);

        binding.spinnerType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                currentBillType = position == 0 ? TYPE_EXPENSE : TYPE_INCOME;
                loadData();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    /**
     * 加载数据
     */
    private void loadData() {
//        // 设置筛选条件
//        viewModel.setFilterType(currentBillType);
//        viewModel.setFilterPeriod(currentPeriod);

        // 加载统计数据
        if (currentChartType == CHART_TYPE_LINE) {
            loadLineChartData();
        } else {
            loadPieChartData();
        }

        // 更新统计信息
        updateStatistics();
    }

    /**
     * 加载折线图数据
     */
    private void loadLineChartData() {
//        long startTime = viewModel.getFilterStartTime();
//        long endTime = viewModel.getFilterEndTime();
//
//        if ("month".equals(currentPeriod)) {
//            // 月度数据：按天显示
//            viewModel.getDailyStatistics().observe(getViewLifecycleOwner(), dailyStats -> {
//                incomeEntries.clear();
//                expenseEntries.clear();
//
//                for (int i = 0; i < dailyStats.size(); i++) {
//                    BillDao.DateAmount stat = dailyStats.get(i);
//                    float day = DateUtils.getDay(stat.date);
//                    incomeEntries.add(new Entry(day, (float) stat.income));
//                    expenseEntries.add(new Entry(day, (float) stat.expense));
//                }
//
//                updateLineChart();
//            });
//        } else if ("year".equals(currentPeriod)) {
//            // 年度数据：按月显示
//            viewModel.getMonthlyStatistics().observe(getViewLifecycleOwner(), monthlyStats -> {
//                incomeEntries.clear();
//                expenseEntries.clear();
//
//                for (int i = 0; i < monthlyStats.size(); i++) {
//                    BillDao.MonthAmount stat = monthlyStats.get(i);
//                    float month = Float.parseFloat(stat.month.split("-")[1]);
//                    incomeEntries.add(new Entry(month, (float) stat.income));
//                    expenseEntries.add(new Entry(month, (float) stat.expense));
//                }
//
//                updateLineChart();
//            });
//        }
    }

    /**
     * 加载饼图数据
     */
    private void loadPieChartData() {
//        long startTime = viewModel.getFilterStartTime();
//        long endTime = viewModel.getFilterEndTime();
//
//        viewModel.getCategoryStatistics().observe(getViewLifecycleOwner(), categoryStats -> {
//            pieEntries.clear();
//
//            float totalAmount = 0f;
//            for (BillDao.CategoryAmount stat : categoryStats) {
//                totalAmount += stat.amount;
//            }
//
//            for (BillDao.CategoryAmount stat : categoryStats) {
//                Category category = viewModel.getCategory(stat.categoryId);
//                if (category != null) {
//                    pieEntries.add(new PieEntry((float) stat.amount, category.getName()));
//                }
//            }
//
//            updatePieChart();
//
//            // 更新中心文字
//            if (totalAmount > 0) {
//                binding.pieChart.setCenterText(
//                        String.format("总%s\n%.2f",
//                                TYPE_INCOME == currentBillType ? "收入" : "支出",
//                                totalAmount)
//                );
//            } else {
//                binding.pieChart.setCenterText("无数据");
//            }
//        });
    }

    /**
     * 更新折线图
     */
    private void updateLineChart() {
        LineChart lineChart = binding.lineChart;

        // 设置收入数据集
        LineDataSet incomeDataSet = new LineDataSet(incomeEntries, "收入");
        incomeDataSet.setColor(Color.parseColor("#4CAF50"));
        incomeDataSet.setCircleColor(Color.parseColor("#4CAF50"));
        incomeDataSet.setLineWidth(2f);
        incomeDataSet.setCircleRadius(4f);
        incomeDataSet.setDrawValues(true);
        incomeDataSet.setValueTextSize(10f);
        incomeDataSet.setValueFormatter(new ValueFormatter() {
            private DecimalFormat df = new DecimalFormat("#.##");
            @Override
            public String getFormattedValue(float value) {
                return df.format(value);
            }
        });

        // 设置支出数据集
        LineDataSet expenseDataSet = new LineDataSet(expenseEntries, "支出");
        expenseDataSet.setColor(Color.parseColor("#F44336"));
        expenseDataSet.setCircleColor(Color.parseColor("#F44336"));
        expenseDataSet.setLineWidth(2f);
        expenseDataSet.setCircleRadius(4f);
        expenseDataSet.setDrawValues(true);
        expenseDataSet.setValueTextSize(10f);
        expenseDataSet.setValueFormatter(new ValueFormatter() {
            private DecimalFormat df = new DecimalFormat("#.##");
            @Override
            public String getFormattedValue(float value) {
                return df.format(value);
            }
        });

        // 添加数据集
        List<ILineDataSet> dataSets = new ArrayList<>();
        dataSets.add(incomeDataSet);
        dataSets.add(expenseDataSet);

        // 设置数据
        LineData lineData = new LineData(dataSets);
        lineChart.setData(lineData);

        // 刷新图表
        lineChart.notifyDataSetChanged();
        lineChart.invalidate();
    }

    /**
     * 更新饼图
     */
    private void updatePieChart() {
        PieChart pieChart = binding.pieChart;

        // 设置数据集
        PieDataSet pieDataSet = new PieDataSet(pieEntries, "");
        pieDataSet.setColors(getPieColors());
        pieDataSet.setSliceSpace(2f);
        pieDataSet.setSelectionShift(10f);
        pieDataSet.setValueTextSize(12f);
        pieDataSet.setValueFormatter(new ValueFormatter() {
            private DecimalFormat df = new DecimalFormat("#.##");
            @Override
            public String getFormattedValue(float value) {
                return df.format(value);
            }
        });

        // 设置数据
        PieData pieData = new PieData(pieDataSet);
        pieChart.setData(pieData);

        // 刷新图表
        pieChart.notifyDataSetChanged();
        pieChart.invalidate();
    }

    /**
     * 获取饼图颜色
     */
    private List<Integer> getPieColors() {
        List<Integer> colors = new ArrayList<>();
        colors.add(Color.parseColor("#FF6B6B"));
        colors.add(Color.parseColor("#4ECDC4"));
        colors.add(Color.parseColor("#45B7D1"));
        colors.add(Color.parseColor("#96CEB4"));
        colors.add(Color.parseColor("#FFEEAD"));
        colors.add(Color.parseColor("#D4A5A5"));
        colors.add(Color.parseColor("#9B59B6"));
        colors.add(Color.parseColor("#3498DB"));
        colors.add(Color.parseColor("#E74C3C"));
        colors.add(Color.parseColor("#95A5A6"));
        return colors;
    }

    /**
     * 显示折线图
     */
    private void showLineChart() {
        currentChartType = CHART_TYPE_LINE;
        binding.lineChart.setVisibility(View.VISIBLE);
        binding.pieChart.setVisibility(View.GONE);
        loadLineChartData();
    }

    /**
     * 显示饼图
     */
    private void showPieChart() {
        currentChartType = CHART_TYPE_PIE;
        binding.lineChart.setVisibility(View.GONE);
        binding.pieChart.setVisibility(View.VISIBLE);
        loadPieChartData();
    }

    /**
     * 更新统计信息
     */
    private void updateStatistics() {
//        viewModel.getTotalIncome().observe(getViewLifecycleOwner(), income -> {
//            binding.tvTotalIncome.setText(String.format("¥%.2f", income));
//        });
//
//        viewModel.getTotalExpense().observe(getViewLifecycleOwner(), expense -> {
//            binding.tvTotalExpense.setText(String.format("¥%.2f", expense));
//        });
//
//        viewModel.getBalance().observe(getViewLifecycleOwner(), balance -> {
//            binding.tvBalance.setText(String.format("¥%.2f", balance));
//        });
    }

    /**
     * 格式化X轴值
     */
    private String formatXAxisValue(float value) {
        if ("month".equals(currentPeriod)) {
            return String.format("%d日", (int) value);
        } else if ("year".equals(currentPeriod)) {
            return String.format("%d月", (int) value);
        }
        return String.valueOf((int) value);
    }

    /**
     * 获取周期值
     */
    private String getPeriodValue(String periodName) {
        switch (periodName) {
            case "周":
                return "week";
            case "月":
                return "month";
            case "年":
                return "year";
            default:
                return "month";
        }
    }

    /**
     * 刷新数据
     */
    public void refresh() {
        loadData();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }
}
