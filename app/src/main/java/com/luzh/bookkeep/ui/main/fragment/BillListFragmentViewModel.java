package com.luzh.bookkeep.ui.main.fragment;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;


import com.luzh.bookkeep.BR;
import com.luzh.bookkeep.R;
import com.luzh.bookkeep.data.DemoRepository;
import com.luzh.bookkeep.data.db.BillRepository;
import com.luzh.bookkeep.entity.AccountEntity;
import com.luzh.bookkeep.entity.BillClassTypeEntity;
import com.luzh.bookkeep.entity.BillListEntity;
import com.luzh.bookkeep.ui.addbill.BillAddActivity;
import com.luzh.bookkeep.ui.editbill.BillEditActivity;
import com.luzh.bookkeep.ui.main.adapter.BillListItemRecycleItemViewModel;
import com.luzh.bookkeep.ui.main.adapter.BillListRecycleItemViewModel;
import com.luzh.bookkeep.ui.main.dialog.ImagePreviewDialog;
import com.luzh.bookkeep.utils.DateUtils;
import com.luzh.bookkeep.utils.PublicParms;
import com.lxj.xpopup.XPopup;

import java.io.Serializable;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import me.luzh.mvvmhabit.base.BaseViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;
import me.luzh.mvvmhabit.utils.StringUtils;
import me.luzh.mvvmhabit.utils.ToastUtils;
import me.tatarka.bindingcollectionadapter2.ItemBinding;
import me.tatarka.bindingcollectionadapter2.OnItemBind;

public class BillListFragmentViewModel extends BaseViewModel<DemoRepository> {




    public int dateInt = 0;
    public int monthInt = 1;
    public int yearInt = 1;

    public ObservableField<String> billListDate =  new ObservableField<>("");//日期
    public ObservableField<String> billListExpense =  new ObservableField<>("0");//本月支出
    public ObservableField<String> billListIncome =  new ObservableField<>("0");//本月收入
    public ObservableField<String> billListBalance =  new ObservableField<>("0");//账户余额
    public ObservableField<Boolean> empty =  new ObservableField<>(false);//

    public Context mContext;

//    List<BillListEntity> billList = new ArrayList<>();
public int currentFilterType = 0; // 0-全部, 1-今日, 2-本周, 3-本月
    private DecimalFormat decimalFormat = new DecimalFormat("0.00");



    private BillRepository billRepository;


    public void initContext(Context context) {
        this.mContext = context;
    }


    public BillListFragmentViewModel(@NonNull Application application) {
        super(application);
        billRepository = new BillRepository(application);
    }
    public BillListFragmentViewModel(@NonNull Application application, DemoRepository model) {
        super(application, model);
        billRepository = new BillRepository(application);

    }


    public BindingCommand addLayout = new BindingCommand(new BindingAction() {
        @Override
        public void call() {

            Log.e("token", PublicParms.token);
            startActivity(BillAddActivity.class);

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


    private String getDate(boolean isNext,int year,int month){
        System.out.println("year:"+year);
        System.out.println("month:"+month);
        dateInt = DateUtils.getMonthDifferenceFromNow(year, month);
        System.out.println("dateInt:"+dateInt);
        return getDate(isNext,dateInt) ;
    }





    //给RecyclerView添加ObservableList
    public ObservableList<BillListRecycleItemViewModel> observableList = new ObservableArrayList<>();
    //RecyclerView多布局添加ItemBinding
    public ItemBinding<BillListRecycleItemViewModel> itemBinding = ItemBinding.of(new OnItemBind<BillListRecycleItemViewModel>() {
        @Override
        public void onItemBind(@NonNull ItemBinding itemBinding, int position, BillListRecycleItemViewModel item) {
            itemBinding.set(BR.viewModel, R.layout.item_bill_list);
        }
    });

    /**
     * 初始化数据库数据
     */
    public void initDB() {
        loadBillsByFilter(currentFilterType);
    }

    /**
     * 根据筛选类型加载账单数据
     * @param filterType 0-全部, 1-今日, 2-本周, 3-本月
     */
    public void loadBillsByFilter(int filterType) {
        currentFilterType = filterType;
        billListExpense.set("0.00");
        billListIncome.set("0.00");
        billListBalance.set("0.00");
        observableList.clear();

        try {
            List<BillListEntity> allBills = billRepository.getBills();
            List<BillListEntity> filteredBills = filterBills(allBills, filterType);

            // 按日期分组并计算统计数据
            Map<String, List<BillListEntity>> groupedBills = groupBillsByDate(filteredBills);
            calculateStatistics(filteredBills);

            // 构建显示数据
            buildDisplayData(groupedBills);

        } catch (Exception e) {
            e.printStackTrace();
            Log.e("BillList", "加载账单数据异常: " + e.getMessage());
        }
    }

    /**
     * 根据筛选类型过滤账单
     */
    private List<BillListEntity> filterBills(List<BillListEntity> bills, int filterType) {
        List<BillListEntity> filtered = new ArrayList<>();
        Date now = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String currentDate = sdf.format(now);

        switch (filterType) {
            case 0: // 全部
                filtered.addAll(bills);
                break;
            case 1: // 今日
                for (BillListEntity bill : bills) {
                    if (bill.billTime != null && bill.billTime.startsWith(currentDate)) {
                        filtered.add(bill);
                    }
                }
                break;
            case 2: // 本周
                Calendar calendar = Calendar.getInstance();
                calendar.setFirstDayOfWeek(Calendar.MONDAY);
                calendar.setTime(now);

                // 设置到本周一 00:00:00
                calendar.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
                calendar.set(Calendar.HOUR_OF_DAY, 0);
                calendar.set(Calendar.MINUTE, 0);
                calendar.set(Calendar.SECOND, 0);
                calendar.set(Calendar.MILLISECOND, 0);
                Date weekStart = calendar.getTime();

                // 设置到本周日 23:59:59
                calendar.set(Calendar.DAY_OF_WEEK, Calendar.SUNDAY);
                calendar.set(Calendar.HOUR_OF_DAY, 23);
                calendar.set(Calendar.MINUTE, 59);
                calendar.set(Calendar.SECOND, 59);
                calendar.set(Calendar.MILLISECOND, 999);
                Date weekEnd = calendar.getTime();

                Log.d("BillList", "本周范围: " + weekStart + " 到 " + weekEnd);

                for (BillListEntity bill : bills) {
                    Log.d("BillList", "正在处理账单: " + bill.billTime);
                    if (bill.billTime != null) {
                        try {
                            Date billDateTime = parseBillTime(bill.billTime);

                            if (billDateTime != null) {
                                if (!billDateTime.before(weekStart) && !billDateTime.after(weekEnd)) {
                                    filtered.add(bill);
                                    Log.d("BillList", "✓ 匹配本周账单: " + bill.billTime);
                                }
                            }
                        } catch (Exception e) {
                            Log.e("BillList", "处理时间失败: " + bill.billTime);
                            e.printStackTrace();
                        }
                    }
                }
                break;

            case 3: // 本月
                String currentMonth = currentDate.substring(0, 7); // yyyy-MM
                for (BillListEntity bill : bills) {
                    if (bill.billTime != null && bill.billTime.startsWith(currentMonth)) {
                        filtered.add(bill);
                    }
                }
                break;
        }
        return filtered;
    }

    /**
     * 按日期分组账单
     */
    private Map<String, List<BillListEntity>> groupBillsByDate(List<BillListEntity> bills) {
        Map<String, List<BillListEntity>> groupedMap = new LinkedHashMap<>();

        // 按日期分组并排序
        for (BillListEntity bill : bills) {
            if (bill.billTime != null && bill.billTime.length() >= 10) {
                String dateKey = bill.billTime.substring(0, 10); // yyyy-MM-dd
                if (!groupedMap.containsKey(dateKey)) {
                    groupedMap.put(dateKey, new ArrayList<>());
                }
                groupedMap.get(dateKey).add(bill);
            }
        }

        return groupedMap;
    }

    /**
     * 计算统计数据
     */
    private void calculateStatistics(List<BillListEntity> bills) {
        double totalIncome = 0.0;
        double totalExpense = 0.0;

        for (BillListEntity bill : bills) {
            if (getBillCategoryById(bill.billTypeId) == 2) { // 收入
                totalIncome += bill.billMoney;
            } else if (getBillCategoryById(bill.billTypeId) == 1) { // 支出
                totalExpense += bill.billMoney;
            }
        }

        billListIncome.set(decimalFormat.format(totalIncome));
        billListExpense.set(decimalFormat.format(totalExpense));
        billListBalance.set(decimalFormat.format(totalIncome - totalExpense));
    }

    /**
     * 构建显示数据
     */
    private void buildDisplayData(Map<String, List<BillListEntity>> groupedBills) {
        // 按日期倒序排列
        List<Map.Entry<String, List<BillListEntity>>> sortedEntries =
                groupedBills.entrySet()
                        .stream()
                        .sorted((e1, e2) -> e2.getKey().compareTo(e1.getKey()))
                        .collect(Collectors.toList());


        empty.set(sortedEntries.size() <= 0);

        for (Map.Entry<String, List<BillListEntity>> entry : sortedEntries) {
            String date = entry.getKey();
            List<BillListEntity> dailyBills = entry.getValue();

            // 创建日期标题项
            BillListEntity headerEntity = new BillListEntity();
            headerEntity.billTime = date;
            headerEntity.createTime = DateUtils.formatDateStringhhmm(new Date());

            BillListRecycleItemViewModel headerItem = new BillListRecycleItemViewModel(this, headerEntity);

            // 先计算每日收支统计
            double dayIncome = 0.0;
            double dayExpense = 0.0;




            // 然后为每个账单创建子项
            for (BillListEntity bill : dailyBills) {
                BillClassTypeEntity billCategory = getBillCategory(bill.billTypeId);
                int billCategoryById = getBillCategoryById(bill.billTypeId);
                BillListItemRecycleItemViewModel subItem = new BillListItemRecycleItemViewModel(this);
                subItem.billMoney.set(decimalFormat.format(bill.billMoney));
                subItem.distance.set(bill.remark != null ? bill.remark : "");
                subItem.imgBillPhotoUrl.set(bill.billPhoto != null ? bill.billPhoto : bill.billPhotoLocal != null ? bill.billPhotoLocal : "" );
                if(StringUtils.isEmpty(subItem.imgBillPhotoUrl.get())){
                    subItem.imgBillPhotoUrl.set("http://pics.jjsos.cn/" + billCategory.billIcon);
                }
                subItem.billClassTypeEntityObservableField.set(billCategory);
                subItem.billNote.set(billCategory.billClassName + "-" + billCategory.billName);
                subItem.billTime.set(bill.billTime);
                subItem.billTypeId = billCategoryById;
                
                // 加载账户信息
                if (bill.accountId != null) {
                    AccountEntity account = billRepository.getAccountById(bill.accountId);
                    if (account != null) {
                        subItem.accountName.set(account.accountName);
                    } else {
                        subItem.accountName.set("未知账户");
                    }
                } else {
                    subItem.accountName.set("");
                }

                subItem.setBillListEntity(bill);

                headerItem.observableList.add(subItem);

                if (billCategoryById == 2) { // 收入
                    dayIncome += bill.billMoney;
                } else if (billCategoryById == 1) { // 支出
                    dayExpense += bill.billMoney;
                }
            }
            // 设置每日收支统计（在添加子项之前）
            headerItem.dayIncome.set(decimalFormat.format(dayIncome));
            headerItem.dayExpense.set(decimalFormat.format(dayExpense));
            observableList.add(headerItem);
        }
    }



    private int getBillCategoryById(int billTypeId) {
        return billRepository.getCillClassTypeByTypeId(billTypeId);
    }

    private BillClassTypeEntity getBillCategory(int billTypeId) {
        return billRepository.getBillClassTypeById(billTypeId);
    }

    /**
     * 解析账单时间，支持多种格式
     */
    private Date parseBillTime(String timeStr) {
        if (timeStr == null || timeStr.isEmpty()) {
            return null;
        }

        // 尝试不同的时间格式
        SimpleDateFormat[] formats = {
                new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"),
                new SimpleDateFormat("yyyy-MM-dd HH:mm"),
                new SimpleDateFormat("yyyy-MM-dd")
        };

        for (SimpleDateFormat format : formats) {
            try {
                Date date = format.parse(timeStr);
                Log.d("BillList", "成功解析时间: " + timeStr + " -> " + date);
                return date;
            } catch (Exception e) {
                // 继续尝试下一个格式
            }
        }

        Log.w("BillList", "无法解析时间格式: " + timeStr);
        return null;
    }



    /**
     * 刷新数据
     */
    public void refreshData() {
        loadBillsByFilter(currentFilterType);
    }


    public void editActivity(BillListEntity billListEntity) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("extra_bill_entity", (Serializable) billListEntity);
        startActivity(BillEditActivity.class, bundle);
    }

    /**
     * 删除单个账单（供外部调用）
     */
    public void deleteBill(BillListEntity bill) {
        try {
            // 使用新的删除方法，会自动恢复账户余额
            billRepository.deleteBillWithBalanceRestore(bill);

            // 重新加载数据
            loadBillsByFilter(currentFilterType);

            ToastUtils.showShort("删除成功");
        } catch (Exception e) {
            e.printStackTrace();
            ToastUtils.showShort("删除失败：" + e.getMessage());
        }
    }

    public void showImagePreview(String imageUrl) {
        //弹窗显示图片

        //弹窗显示图片
        if (mContext == null) {
            return;
        }

        try {
            // 使用 XPopup 显示自定义图片预览弹窗
            new ImagePreviewDialog(mContext, imageUrl).show();

        } catch (Exception e) {
            e.printStackTrace();
            ToastUtils.showShort("图片加载失败");
        }
    }
}
