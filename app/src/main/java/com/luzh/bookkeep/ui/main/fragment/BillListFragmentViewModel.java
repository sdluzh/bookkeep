package com.luzh.bookkeep.ui.main.fragment;

import android.app.Application;
import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;


import com.luzh.bookkeep.BR;
import com.luzh.bookkeep.R;
import com.luzh.bookkeep.data.DemoRepository;
import com.luzh.bookkeep.data.db.BillRepository;
import com.luzh.bookkeep.entity.BillListEntity;
import com.luzh.bookkeep.ui.addaccount.AccountAddActivity;
import com.luzh.bookkeep.ui.main.adapter.BillListRecycleItemViewModel;
import com.luzh.bookkeep.utils.DateUtils;
import com.luzh.bookkeep.utils.PublicParms;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import me.luzh.mvvmhabit.base.BaseViewModel;
import me.luzh.mvvmhabit.base.MultiItemViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;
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

    public Context mContext;

//    List<BillListEntity> billList = new ArrayList<>();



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
            startActivity(AccountAddActivity.class);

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

    public void initDB() {
        billListExpense.set("0");
        billListIncome.set("0");
        billListBalance.set("0");
        observableList.clear();
        List<BillListEntity> billList = billRepository.getBills();
        for (BillListEntity billListEntity : billList) {
            observableList.add(new BillListRecycleItemViewModel(this, billListEntity));
        }
    }


//    public void databaseClass(){
//
//        observableList.clear();
//        billListExpense.set("0");
//        billListIncome.set("0");
//        billListBalance.set("0");
//
//        try {
//            System.out.println("数据库:查询");
//            billList = new ArrayList<>();
//            Map<String,List<BillListEntity.BillListBean>> billListBeanMap = new HashMap<>();
//
//
//            ArrayList<HashMap<String, Object>> listDb = AccountBookSQLite.getInstance(mContext).getTableSqlStr(
//                    "SELECT " +
//                            "type_id as typeId" +
//                            ",money" +
//                            ",classify_id as classifyId" +
//                            ",account_id as accountId" +
//                            ",bill_photo as billPhoto" +
//                            ",bill_photo_local as billPhotoLocal" +
//                            ",remark" +
//                            ",bill_time as billTime" +
//                            ",createtime "+
//                            " FROM bill WHERE billTime LIKE '" + billListDate.get() + "%" + "' ORDER BY billTime DESC;");
//
//            if(listDb.size() > 0){
//                // 按 typeName（即大类名称）分组
//                System.out.println("数据库:"+listDb.size());
//
//                for (int i = 0; i < listDb.size(); i++) {
//                    HashMap<String, Object> map = listDb.get(i);
//                    Log.e("获取数据：",map.toString());
//
//
//                    int typeId = map.get("typeId") != null  ? Integer.parseInt(map.get("typeId").toString()) : 0;
//                    String money = map.get("money") != null  ? map.get("money").toString() : "";
//                    int classifyId =map.get("classifyId") != null  ? Integer.parseInt(map.get("classifyId").toString()) : 0;
//                    String accountId = map.get("accountId") != null  ? map.get("accountId").toString() : "";
//                    String billPhoto = map.get("billPhoto") != null  ? map.get("billPhoto").toString() : "";
//                    String billPhotoLocal = map.get("billPhotoLocal") != null  ? map.get("billPhotoLocal").toString() : "";
//                    String remark =  map.get("remark") != null  ? map.get("remark").toString() : "";
//                    String billTime = map.get("billTime") != null  ? map.get("billTime").toString() : "";
//                    String createtime = map.get("createtime") != null  ? map.get("createtime").toString() : "";
//
//                    if(typeId == 1){
//                        billListExpense.set(Integer.parseInt(billListExpense.get()) + Integer.parseInt(money) + "" );
//                    }else if(typeId == 2) {
//                        billListIncome.set(Integer.parseInt(billListIncome.get()) + Integer.parseInt(money) +"" );
//                    }
//
//
//                    List<BillListEntity.BillListBean> billListBeanList = billListBeanMap.get(billTime);
//                    if (billListBeanList == null || billListBeanList.size() <= 0) {
//                        billListBeanList = new ArrayList<>();
//                        BillListEntity.BillListBean billListBean = new BillListEntity.BillListBean();
//                        BillListEntity.BillListItem billListItem = new BillListEntity.BillListItem();
//
//                        billListBean.setBillTime(billTime);
//                        billListBean.setTypeId(typeId+"");
//                        billListBean.setMoney(money);
//                        billListBean.setClassifyId(classifyId+"");
//                        billListBean.setAccountId(accountId);
//                        billListBean.setBillPhoto(billPhoto);
//                        billListBean.setBillPhotoLocal(billPhotoLocal);
//                        billListBean.setRemark(remark);
//                        billListBean.setBillTime(billTime);
//
//                        billListItem.setBillIcon(getBillItemFill(true,classifyId + ""));
//                        billListItem.setBillName(getBillItemFill(false,classifyId + ""));
//                        billListItem.setbTime(DateUtils.formatDateHHmm(createtime));
//
//                        billListBean.setBillListItem(billListItem);
//                        billListBeanList.add(billListBean);
//
//                        billListBeanMap.put(billTime, billListBeanList);
//                    }else {
//                        BillListEntity.BillListBean billListBean = new BillListEntity.BillListBean();
//                        BillListEntity.BillListItem billListItem = new BillListEntity.BillListItem();
//
//                        billListBean.setBillTime(billTime);
//                        billListBean.setTypeId(typeId+"");
//                        billListBean.setMoney(money);
//                        billListBean.setClassifyId(classifyId+"");
//                        billListBean.setAccountId(accountId);
//                        billListBean.setBillPhoto(billPhoto);
//                        billListBean.setBillPhotoLocal(billPhotoLocal);
//                        billListBean.setRemark(remark);
//                        billListBean.setBillTime(billTime);
//
//                        billListItem.setBillIcon(getBillItemFill(true,classifyId + ""));
//                        billListItem.setBillName(getBillItemFill(false,classifyId + ""));
//                        billListItem.setbTime(DateUtils.formatDateHHmm(createtime));
//
//                        billListBean.setBillListItem(billListItem);
//
//
//                        billListBeanList.add(billListBean);
//                        billListBeanMap.put(billTime, billListBeanList);
//                    }
//                }
//            }
//
//            List<Map.Entry<String, List<BillListEntity.BillListBean>>> sortedEntries =
//                    billListBeanMap.entrySet()
//                            .stream()
////                            .sorted(Map.Entry.comparingByKey()) // 升序
//                             .sorted(Map.Entry.<String, List<BillListEntity.BillListBean>>comparingByKey().reversed()) // 降序
//                            .collect(Collectors.toList());
//
//            for (Map.Entry<String, List<BillListEntity.BillListBean>> entry : sortedEntries) {
//
//                String billTime = entry.getKey();
//                String weekFromYMD = DateUtils.getWeekFromYMD2(billTime);
//                int billIncome = 0;
//                int billExpense = 0;
//                List<BillListEntity.BillListBean> value = entry.getValue();
//                for (BillListEntity.BillListBean billListBean : value) {
//                    if( billListBean.getTypeId().equals("1")){
//                        billExpense += Integer.parseInt(billListBean.getMoney());
//                    }else if( billListBean.getTypeId().equals("2")){
//                        billIncome += Integer.parseInt(billListBean.getMoney());
//                    }
//                }
//                BillListEntity billListEntity = new BillListEntity();
//                billListEntity.setBillTime(DateUtils.formatDateToYMD2(billTime));
//                billListEntity.setBillWeek(weekFromYMD);
//                billListEntity.setBillIncome(billIncome+"");
//                billListEntity.setBillExpense(billExpense+"");
//                billListEntity.setBillList( value);
//                billList.add(billListEntity);
//
//
//                BillListRecycleItemViewModel item = new  BillListRecycleItemViewModel(this, billListEntity);
//                //条目类型为头布局
//                observableList.add(item);
//
//            }
//
//
//           /* for (Map.Entry<String, List<BillListEntity.BillListBean>> entry : billListBeanMap.entrySet()) {
//                String billTime = entry.getKey();
//                String weekFromYMD = DateUtils.getWeekFromYMD2(billTime);
//                int billIncome = 0;
//                int billExpense = 0;
//                List<BillListEntity.BillListBean> value = entry.getValue();
//                for (BillListEntity.BillListBean billListBean : value) {
//                    if( billListBean.getTypeId().equals("1")){
//                        billExpense += Integer.parseInt(billListBean.getMoney());
//                    }else if( billListBean.getTypeId().equals("2")){
//                        billIncome += Integer.parseInt(billListBean.getMoney());
//                    }
//                }
//                BillListEntity billListEntity = new BillListEntity();
//                billListEntity.setBillTime(DateUtils.formatDateToYMD2(billTime));
//                billListEntity.setBillWeek(weekFromYMD);
//                billListEntity.setBillIncome(billIncome+"");
//                billListEntity.setBillExpense(billExpense+"");
//                billListEntity.setBillList( value);
//                billList.add(billListEntity);
//
//
//                BillListRecycleItemViewModel item = new  BillListRecycleItemViewModel(this, billListEntity);
//                //条目类型为头布局
//                observableList.add(item);
//            }*/
//
//            billListBalance.set(Integer.parseInt(billListIncome.get())-Integer.parseInt(billListExpense.get())+"");
//
//
//
//
//
//        }catch (Exception e){
//            e.printStackTrace();
//            Log.e("异常：",e.toString());
//        }
//    }
//
//    public String getBillItemFill(boolean isIcon,String classifyId){
//        String string = "";
//        if(isIcon){
//            string ="http://pic.sdluzh.top/" + AccountBookSQLite.getInstance(mContext).getScalarSqlStr("select icon from billclass where id = '" + classifyId + "'") ;
//        }else {
//            string = AccountBookSQLite.getInstance(mContext).getScalarSqlStr("select name from billclass where id = '" + classifyId + "'") ;
//        }
//        System.out.println("string:"+string);
//        return string;
//    }

}
