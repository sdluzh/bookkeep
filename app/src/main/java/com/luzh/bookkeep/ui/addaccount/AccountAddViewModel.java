package com.luzh.bookkeep.ui.addaccount;

import android.app.Application;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;

import com.luzh.bookkeep.BR;
import com.luzh.bookkeep.R;
import com.luzh.bookkeep.data.DemoRepository;
import com.luzh.bookkeep.data.db.BillRepository;
import com.luzh.bookkeep.entity.BillBook;
import com.luzh.bookkeep.entity.BillClassTypeEntity;
import com.luzh.bookkeep.entity.BillListEntity;
import com.luzh.bookkeep.javabean.ClassTypeBean;
import com.luzh.bookkeep.javabean.JavaBean;
import com.luzh.bookkeep.ui.addaccount.adapter.AccountAddItemViewModel;
import com.luzh.bookkeep.ui.addaccount.dialog.BillAddAccountClassXpopup;
import com.luzh.bookkeep.ui.addaccount.dialog.OnBillAddAccountListener;
import com.lxj.xpopup.XPopup;
import com.qiniu.android.common.FixedZone;
import com.qiniu.android.storage.Configuration;
import com.qiniu.android.storage.UploadManager;
import com.qiniu.android.storage.UploadOptions;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import me.luzh.mvvmhabit.base.BaseViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;
import me.luzh.mvvmhabit.binding.command.BindingConsumer;
import me.luzh.mvvmhabit.bus.event.SingleLiveEvent;
import me.luzh.mvvmhabit.http.ApiDisposableObserver;
import me.luzh.mvvmhabit.utils.RxUtils;
import me.luzh.mvvmhabit.utils.ToastUtils;
import me.tatarka.bindingcollectionadapter2.BindingViewPagerAdapter;
import me.tatarka.bindingcollectionadapter2.ItemBinding;

public class AccountAddViewModel extends BaseViewModel<DemoRepository> {

    public ObservableField<String> addTitle =  new ObservableField<>("默认账本");
    private List<String> itemPageTitleList = new ArrayList<>();


    AccountAddActivity mActivity;
    Context mContext;

    private UploadManager uploadManager;

    Configuration config = new Configuration.Builder()
            .zone(FixedZone.zoneAs0) // 设置区域，指定不同区域的上传域名、备用域名、备用IP。
            .build();
    private UploadManager uploadManagerJj;
    Configuration configJj = new Configuration.Builder()
            .zone(FixedZone.zone0) // 设置区域，指定不同区域的上传域名、备用域名、备用IP。
            .build();
    public static final int CAMERA_REQUEST_ONE = 11111;//拍照

    // 用于存储用户选择的日期和时间
    private Calendar selectedDateTime = Calendar.getInstance();

    private BillRepository billRepository;




    //给ViewPager添加ObservableList
    public ObservableList<AccountAddItemViewModel> items = new ObservableArrayList<>();
    //给ViewPager添加ItemBinding
    public ItemBinding<AccountAddItemViewModel> itemBinding = ItemBinding.of(BR.viewModel, R.layout.add_bill_item_viewpager);

    private AccountAddItemViewModel itemViewModel;

    public UIChangeObservable uc = new UIChangeObservable();


    List<BillClassTypeEntity> billClassTypeEntityList = new ArrayList<>();

    public BillClassTypeEntity mBillClassTypeEntity ;

    public static class UIChangeObservable {
        public SingleLiveEvent<Integer> shotEvent = new SingleLiveEvent<>();
    }


    public AccountAddViewModel(@NonNull Application application, DemoRepository model) {
        super(application, model);

        uploadManager = new UploadManager(config);
        uploadManagerJj = new UploadManager(configJj);
        billRepository = new BillRepository(application);

    }




    //给ViewPager添加PageTitle
    public final BindingViewPagerAdapter.PageTitles<AccountAddItemViewModel> pageTitles = new BindingViewPagerAdapter.PageTitles<AccountAddItemViewModel>() {
        @Override
        public CharSequence getPageTitle(int position, AccountAddItemViewModel item) {
            switch ( position){
                case 0:
                case 1:
                case 2:
                    return itemPageTitleList.get(position);
                default:
                    return "条目" + position;

            }

        }
    };
    //ViewPager切换监听
    public BindingCommand<Integer> onPageSelectedCommand = new BindingCommand<>(new BindingConsumer<Integer>() {
        @Override
        public void call(Integer index) {
            Log.d("TAG", "onPageSelected: " + index);
            itemViewModel = items.get(index);
            databaseClass(itemPageTitleList.get(index));
            itemViewModel.addBillSortTwo.set(index == 0 ? "伙食费" : "工资");
        }
    });


    public void itemViewModelSetString(boolean isLocal,String string){
        if(isLocal){
            itemViewModel.addBillPhotoLocal.set(string);
        }else {
            itemViewModel.addBillPhoto.set(string);
        }
    }


    /**
     * 添加图片(拍摄或者相册)
     */
    public void addBillPhoto() {
       uc.shotEvent.setValue(CAMERA_REQUEST_ONE);
    }

    /**
     * 时间选择器
     */
    public void timePicker() {
        showDatePicker();
    }


    /**
     * 绑定Activity和Context
     * @param activity
     * @param context
     */
    public void bindActivityContext(AccountAddActivity activity,Context  context){
        mActivity=activity;
        mContext=context;

        itemPageTitleList.add("支出");
        itemPageTitleList.add("收入");
//        itemPageTitleList.add("转账");
        //模拟3个ViewPager页面
        for (int i = 1; i <= 2; i++) {
            AccountAddItemViewModel itemViewModel = new AccountAddItemViewModel(this, itemPageTitleList.get(i-1));
            items.add(itemViewModel);
        }

        itemViewModel = items.get(0);
        databaseClass(itemPageTitleList.get(0));

    }








    public BindingCommand backOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            finish();
        }
    });

    /**
     * 添加账单
     */
    public BindingCommand saveOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            AccountBook();
            finish();
        }
    });

    /**
     * 添加账单下一步
     */
    public BindingCommand AddBillNextOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            //点击之后将逻辑转到activity中处理
            AccountBook();
        }
    });

    /***
     * 添加账单完成
     */
    public BindingCommand AddBillCompleteOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {

            AccountBook();
            finish();

        }
    });

    private void AccountBook() {
        String time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());

        String billMoney = itemViewModel.billMoney.get();

        if (TextUtils.isEmpty(billMoney)) {
            ToastUtils.showShort("请输入金额！");
            return;
        }

        String classType = itemViewModel.addBillSortTwo.get();
        String billPhoto = itemViewModel.addBillPhoto.get();
        String billPhotoLocal = itemViewModel.addBillPhotoLocal.get();
        String remark = itemViewModel.etRemark.get();
        String billTime = itemViewModel.addBillTime.get();

        if(mBillClassTypeEntity == null){
            mBillClassTypeEntity = billRepository.getCillClassTypeByName(classType);
        }
        BillBook billBook = billRepository.getBookNameByName("默认账本");

        BillListEntity billListEntity = new BillListEntity( billTime, 0, mBillClassTypeEntity.id, Double.parseDouble(billMoney), billBook.id, billPhoto, billPhotoLocal, remark, "0", "0", billBook.userId, "", time, "");

        billRepository.addBill(billListEntity);

    }

    public void qiNiuGet(File file, int code, Uri uri, String luzh) {


        model.qiNiuGet(luzh)
                .compose(RxUtils.schedulersTransformer())
                .doOnSubscribe(this)
                .subscribe(new ApiDisposableObserver<String>() {
                    @Override
                    public void onResult(@NonNull String entity) {

                        try {
                            if (luzh.equals("1")) {


                                uploadManager.put(file, null, entity, (key, info, response) -> {
//                            Log.e("上传成功：",key);
                                    try {
                                        Log.e("上传成功：", info.toString());
                                        Log.e("上传成功：", response.toString());

                                        if (info.isOK()) {
                                            savePhotoImg(response.optString("hash"), luzh);

                                            itemViewModelSetString(false, "http://pic.sdluzh.top/" + response.optString("hash"));

                                        } else {
                                            ToastUtils.showLong("当前网络信号异常，请尽快恢复网络");
                                        }
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                }, new UploadOptions(null, null, false, (key, percent) -> {
                                    int num = (int) (percent * 100);
                                    switch (code) {
                                        case CAMERA_REQUEST_ONE:
                                            if (num > 99) {
                                            } else {
                                            }
                                            break;

                                    }
                                }, null));

                            } else {
                                uploadManagerJj.put(file, null, entity, (key, info, response) -> {
//                            Log.e("上传成功：",key);
                                    Log.e("上传成功：", info.toString());
                                    Log.e("上传成功：", response.toString());

                                    if (info.isOK()) {
                                        savePhotoImg(response.optString("hash"), luzh);

                                        itemViewModelSetString(false, "http://pic.jjsos.cn/" + response.optString("hash"));

                                    } else {
                                        ToastUtils.showLong("当前网络信号异常，请尽快恢复网络");
                                    }

                                }, new UploadOptions(null, null, false, (key, percent) -> {
                                    int num = (int) (percent * 100);
                                    switch (code) {
                                        case CAMERA_REQUEST_ONE:
                                            if (num > 99) {
                                            } else {
                                            }
                                            break;

                                    }
                                }, null));
                            }
                        }catch (Exception e){
                            e.printStackTrace();
                        }

                    }

                    @Override
                    public void onError(Throwable e) {
                        super.onError(e);
                    }


                    @Override
                    public void onComplete() {

                    }
                });

    }

    private void savePhotoImg(String img,String luzh) {
        model.savephoto(img,luzh)
                .compose(RxUtils.schedulersTransformer()) //线程调度
                .doOnSubscribe(new Consumer<Disposable>() {
                    @Override
                    public void accept(Disposable disposable) throws Exception {
                        showDialog("正在请求...");
                    }
                })
                .subscribe(new ApiDisposableObserver<JavaBean>() {

                    @Override
                    public void onResult(JavaBean s) {
                    }

                    @Override
                    public void onError(Throwable throwable) {
                        //关闭对话框
                        dismissDialog();
                    }

                    @Override
                    public void onComplete() {
                        //关闭对话框
                        dismissDialog();
                    }
                });


    }


    public void databaseClass(String text){
        try {
//            billClassTypeEntityList = billRepository.loadAllCategory(text.equals("收入") ? BillClassTypeEntity.TYPE_EXPENSE : BillClassTypeEntity.TYPE_INCOME);
        }catch (Exception e){
            e.printStackTrace();
        }

    }


    public void showAccountAddClassDialog(String SortStr){



        List<ClassTypeBean> billClassBeanList = billRepository.getGroupedClassTypes(SortStr.equals("支出") ? BillClassTypeEntity.TYPE_EXPENSE : BillClassTypeEntity.TYPE_INCOME);


        new XPopup.Builder(mContext)
                .dismissOnBackPressed(false)//点击返回不能取消弹窗
                .dismissOnTouchOutside(false)//点击空白处不能取消弹窗
                .asCustom(new BillAddAccountClassXpopup(mContext,billClassBeanList, new OnBillAddAccountListener() {

                    @Override
                    public void onSuccess(Object o) {

                        BillClassTypeEntity billClassTypeEntity = (BillClassTypeEntity) o;
                        itemViewModel.addBillSortTwo.set(billClassTypeEntity.billName);
                        mBillClassTypeEntity = billClassTypeEntity;

                    }
                })).show();
    }
//
//
//
//
//    // 第一步：显示日期选择器
    private void showDatePicker() {
        int year = selectedDateTime.get(Calendar.YEAR);
        int month = selectedDateTime.get(Calendar.MONTH);
        int day = selectedDateTime.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                mContext,
                (view, year1, month1, dayOfMonth) -> {
                    // 设置选择的日期
                    selectedDateTime.set(year1, month1, dayOfMonth);
//                    // 日期选择后，弹出时间选择器
                    showTimePicker();
                    // 格式化并显示
//                    displaySelectedDateTime();

                },
                year, month, day
        );
        datePickerDialog.show();
    }
    // 第二步：显示时间选择器
    private void showTimePicker() {
        int hour = selectedDateTime.get(Calendar.HOUR_OF_DAY);
        int minute = selectedDateTime.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(
                mContext,
                (view, hourOfDay, minute1) -> {
                    // 设置选择的时间
                    selectedDateTime.set(Calendar.HOUR_OF_DAY, hourOfDay);
                    selectedDateTime.set(Calendar.MINUTE, minute1);

                    // 格式化并显示
                    displaySelectedDateTime();
                },
                hour, minute, false); // true 表示 24 小时制
        timePickerDialog.show();
    }
    // 格式化并显示选择的日期时间
    private void displaySelectedDateTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.CHINA);
        String dateTimeStr = sdf.format(selectedDateTime.getTime());
//        textViewSelectedDateTime.setText("你选择的时间是：\n" + dateTimeStr);
//        batteryTimes.set(dateTimeStr);
        itemViewModel.addBillTime.set(dateTimeStr);
//        // 可选：Toast 提示
        ToastUtils.showShort("已选择: " + dateTimeStr);
    }


}
