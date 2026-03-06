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
    // 当前账单类型
    private int currentBillType = TYPE_EXPENSE;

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
        viewModel.initContext(getActivity());
        viewModel.initData();

        setupCharts();
        setupTabLayout();
        setupSpinners();
        setupDataObservers();
        initSwipeRefresh();
    }

    /**
     * 初始化下拉刷新
     */
    private void initSwipeRefresh() {
        binding.swipeRefresh.setColorSchemeResources(
                R.color.colorPrimary,
                R.color.colorAccent,
                R.color.colorPrimaryDark
        );
        
        binding.swipeRefresh.setOnRefreshListener(() -> {
            refresh();
            binding.swipeRefresh.setRefreshing(false);

        });
    }

    /**
     * 设置数据观察者
     */
    private void setupDataObservers() {
        // 观察 X 轴日期标签
        viewModel.xAxisLabels.observe(this, labels -> {
            if (labels != null) {
                updateLineChartXAxis(labels);
            }
        });
        
        // 观察折线图数据
        viewModel.lineChartData.observe(this, lineData -> {
            if (lineData != null) {
                binding.lineChart.setData(lineData);
                binding.lineChart.notifyDataSetChanged();
                binding.lineChart.invalidate();
            }
        });

        // 观察饼图数据
        viewModel.pieChartData.observe(this, pieData -> {
            if (pieData != null) {
                binding.pieChart.setData(pieData);

                // 根据选择的类型更新中心文字
                int filterType = viewModel.billTypeFilter.get();
                String centerText;
                if (filterType == 0) {
                    centerText = "全部收支";
                } else if (filterType == TYPE_EXPENSE) {
                    centerText = "支出分类";
                } else {
                    centerText = "收入分类";
                }
                updatePieChartCenterText(centerText);

                binding.pieChart.notifyDataSetChanged();
                binding.pieChart.invalidate();
            }
        });
    }

    /**
     * 设置下拉刷新
     */
    private void setupSwipeRefresh() {
        // 如果父布局有 SwipeRefreshLayout，可以在这里设置
        // 或者使用 BindingCommand 绑定刷新按钮
        binding.cardSummary.setOnClickListener(v -> {
            refresh();
        });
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

        // 设置 X 轴
        XAxis xAxis = lineChart.getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawGridLines(false);
        xAxis.setGranularity(1f);
        xAxis.setLabelCount(7, true); // 最多显示 7 个标签

        // 设置 Y 轴（左侧）
        YAxis leftAxis = lineChart.getAxisLeft();
        leftAxis.setDrawGridLines(true);
        leftAxis.setGridColor(Color.parseColor("#eeeeee"));
        leftAxis.setValueFormatter(new ValueFormatter() {
            @Override
            public String getFormattedValue(float value) {
                return String.valueOf((int) value);
            }
        });

        // 禁用右侧 Y 轴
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
     * 更新折线图 X 轴标签
     */
    private void updateLineChartXAxis(List<String> labels) {
        XAxis xAxis = binding.lineChart.getXAxis();
        xAxis.setValueFormatter(new ValueFormatter() {
            @Override
            public String getFormattedValue(float value) {
                int index = (int) value;
                if (index >= 0 && index < labels.size()) {
                    return labels.get(index);
                }
                return "";
            }
        });
        binding.lineChart.invalidate();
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
        pieChart.setDragDecelerationFrictionCoef(0.95f);
        pieChart.setDrawHoleEnabled(true);
        pieChart.setHoleColor(Color.WHITE);
        pieChart.setHoleRadius(40f);
        pieChart.setTransparentCircleRadius(45f);
        pieChart.setTransparentCircleColor(Color.WHITE);
        pieChart.setTransparentCircleAlpha(100);

        // 设置中心文字
        pieChart.setDrawCenterText(true);
        updatePieChartCenterText("分类占比");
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
     * 更新饼图中心文字
     */
    private void updatePieChartCenterText(String text) {
        binding.pieChart.setCenterText(text);
        binding.pieChart.invalidate();
    }


    /**
     * 设置 TabLayout
     */
    private void setupTabLayout() {
        TabLayout tabLayout = binding.tabLayout;

        // 添加 Tab
        TabLayout.Tab lineChartTab = tabLayout.newTab();
        lineChartTab.setText("趋势图");
        tabLayout.addTab(lineChartTab);

        TabLayout.Tab pieChartTab = tabLayout.newTab();
        pieChartTab.setText("分类占比");
        tabLayout.addTab(pieChartTab);

        // 设置 Tab 选择监听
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
    /**
     * 设置时间周期选择器
     */
    private void setupSpinners() {
        // 设置时间周期 Spinner
        String[] periods = {"最近 7 天", "最近 30 天", "最近 3 个月", "最近 1 年"};
        ArrayAdapter<String> periodAdapter = new ArrayAdapter<>(getContext(),
                android.R.layout.simple_spinner_item, periods);
        periodAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerPeriod.setAdapter(periodAdapter);
        binding.spinnerPeriod.setSelection(0); // 默认选择"最近 7 天"

        binding.spinnerPeriod.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                int[] timeTypes = {
                        BillReportFragmentViewModel.TIME_FILTER_LAST_7_DAYS,
                        BillReportFragmentViewModel.TIME_FILTER_LAST_30_DAYS,
                        BillReportFragmentViewModel.TIME_FILTER_LAST_3_MONTHS,
                        BillReportFragmentViewModel.TIME_FILTER_LAST_1_YEAR
                };
                viewModel.setTimeFilterType(timeTypes[position]);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        // 设置账单类型 Spinner（支出/收入）
        String[] billTypes = {"全部", "支出", "收入"};
        ArrayAdapter<String> typeAdapter = new ArrayAdapter<>(getContext(),
                android.R.layout.simple_spinner_item, billTypes);
        typeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerType.setAdapter(typeAdapter);
        binding.spinnerType.setSelection(0); // 默认选择"全部"

        binding.spinnerType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                int billType;
                String centerText;
                switch (position) {
                    case 0: // 全部
                        billType = 0;
                        centerText = "全部收支";
                        currentBillType = 0;
                        break;
                    case 1: // 支出
                        billType = TYPE_EXPENSE;
                        currentBillType = TYPE_EXPENSE;
                        centerText = "支出分类";
                        break;
                    case 2: // 收入
                        billType = TYPE_INCOME;
                        currentBillType = TYPE_INCOME;
                        centerText = "收入分类";
                        break;
                    default:
                        billType = 0;
                        centerText = "分类占比";
                        break;
                }
                viewModel.setBillTypeFilter(billType);
                // 更新饼图中心文字
                updatePieChartCenterText(centerText);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

    }

    /**
     * 显示折线图
     */
    private void showLineChart() {
        currentChartType = CHART_TYPE_LINE;
        binding.lineChart.setVisibility(View.VISIBLE);
        binding.pieChart.setVisibility(View.GONE);
    }

    /**
     * 显示饼图
     */
    private void showPieChart() {
        currentChartType = CHART_TYPE_PIE;
        binding.lineChart.setVisibility(View.GONE);
        binding.pieChart.setVisibility(View.VISIBLE);
    }

    /**
     * 刷新数据
     */
    public void refresh() {
        viewModel.loadStatisticsData();
    }

    @Override
    public void onResume() {
        super.onResume();
        // 页面恢复时刷新数据
        refresh();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }
}
