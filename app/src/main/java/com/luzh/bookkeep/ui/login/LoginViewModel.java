package com.luzh.bookkeep.ui.login;

import android.app.Application;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;

import com.luzh.bookkeep.data.DemoRepository;
import com.luzh.bookkeep.data.db.BillRepository;
import com.luzh.bookkeep.javabean.LoginBean;
import com.luzh.bookkeep.ui.main.MainActivity;
import com.luzh.bookkeep.ui.register.RegisterActivity;
import com.luzh.bookkeep.utils.PublicParms;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import me.luzh.mvvmhabit.base.BaseViewModel;
import me.luzh.mvvmhabit.binding.command.BindingAction;
import me.luzh.mvvmhabit.binding.command.BindingCommand;
import me.luzh.mvvmhabit.binding.command.BindingConsumer;
import me.luzh.mvvmhabit.bus.event.SingleLiveEvent;
import me.luzh.mvvmhabit.http.ApiDisposableObserver;
import me.luzh.mvvmhabit.utils.RxUtils;
import me.luzh.mvvmhabit.utils.StringUtils;
import me.luzh.mvvmhabit.utils.ToastUtils;

/**
 * Created by goldze on 2017/7/17.
 */

public class LoginViewModel extends BaseViewModel<DemoRepository> {
    //用户名的绑定
    public ObservableField<String> userName = new ObservableField<>("");
    //密码的绑定
    public ObservableField<String> password = new ObservableField<>("");
    //用户名清除按钮的显示隐藏绑定
    public ObservableInt clearBtnVisibility = new ObservableInt();
    //封装一个界面发生改变的观察者
    public UIChangeObservable uc = new UIChangeObservable();
    private BillRepository billRepository;



    public class UIChangeObservable {
        //密码开关观察者
        public SingleLiveEvent<Boolean> pSwitchEvent = new SingleLiveEvent<>();
    }

    public LoginViewModel(@NonNull Application application, DemoRepository repository) {
        super(application, repository);
        //从本地取得数据绑定到View层
        userName.set(model.getUserName());
        password.set(model.getPassword());
        billRepository = new BillRepository(getApplication());

    }

    //清除用户名的点击事件, 逻辑从View层转换到ViewModel层
    public BindingCommand clearUserNameOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            userName.set("");
            password.set("");
        }
    });
    //密码显示开关  (你可以尝试着狂按这个按钮,会发现它有防多次点击的功能)
    public BindingCommand passwordShowSwitchOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            //让观察者的数据改变,逻辑从ViewModel层转到View层，在View层的监听则会被调用
            uc.pSwitchEvent.setValue(uc.pSwitchEvent.getValue() == null || !uc.pSwitchEvent.getValue());
        }
    });
    //用户名输入框焦点改变的回调事件
    public BindingCommand<Boolean> onFocusChangeCommand = new BindingCommand<>(new BindingConsumer<Boolean>() {
        @Override
        public void call(Boolean hasFocus) {
            if (hasFocus) {
                clearBtnVisibility.set(View.VISIBLE);
            } else {
                clearBtnVisibility.set(View.INVISIBLE);
            }
        }
    });
    //登录按钮的点击事件
    public BindingCommand loginOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            if (TextUtils.isEmpty(userName.get())) {
                ToastUtils.showShort("请输入账号！");
                return;
            }
            if (TextUtils.isEmpty(password.get())) {
                ToastUtils.showShort("请输入密码！");
                return;
            }
            loginBook(userName.get(), password.get());
        }
    });

    public BindingCommand registerOnClickCommand = new BindingCommand(new BindingAction() {
        @Override
        public void call() {
            startActivity(RegisterActivity.class);
        }
    });

    /**
     * 网络模拟一个登陆操作
     **/
    private void login(final String username, final String password) {

        //RaJava模拟登录
        addSubscribe(model.login(username,password)
                .compose(RxUtils.schedulersTransformer()) //线程调度
                .doOnSubscribe(new Consumer<Disposable>() {
                    @Override
                    public void accept(Disposable disposable) throws Exception {
                        showDialog();
                    }
                })
                .subscribe(new Consumer<Object>() {
                    @Override
                    public void accept(Object o) throws Exception {
                        dismissDialog();
                        //保存账号密码
                        model.saveUserName(username);
                        model.savePassword(password);
                        //MainActivity
                        startActivity(MainActivity.class);
                        //关闭页面
                        finish();
                    }
                }));

    }
    /**
     * 网络登陆操作
     **/
    private void loginBook(final String username, final String password) {
        PublicParms.userName = "";
        PublicParms.userPwd = "";

        model.login(username, password)
                .compose(RxUtils.schedulersTransformer()) //线程调度
                .compose(RxUtils.exceptionTransformer()) // 网络错误的异常转换, 这里可以换成自己的ExceptionHandle
                .doOnSubscribe(this)//请求与ViewModel周期同步
                .doOnSubscribe(new Consumer<Disposable>() {
                    @Override
                    public void accept(Disposable disposable) throws Exception {
                        showDialog("正在请求...");
                    }
                })
                .subscribe(new ApiDisposableObserver<LoginBean>() {

                    @Override
                    public void onResult(LoginBean loginEntity) {
                        // 添加空值检查
                        if (loginEntity != null && loginEntity.getToken() != null) {
                            ToastUtils.showShort("登录成功");
                            //保存账号密码
                            model.saveUserName(username);
                            model.savePassword(password);
                            model.saveToken(loginEntity.getToken());
                            PublicParms.token = loginEntity.getToken();

                            billRepository.addLogin(PublicParms.userName,PublicParms.userPwd,loginEntity.getUserId(),loginEntity.getToken(),"1");


                            //进入DemoActivity页面
                            startActivity(MainActivity.class);
                            //关闭页面
                            finish();
                        } else {
                            ToastUtils.showShort("登录数据解析失败");
                        }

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

//        //RaJava模拟登录
//        addSubscribe(model.login()
//                .compose(RxUtils.schedulersTransformer()) //线程调度
//                .doOnSubscribe(new Consumer<Disposable>() {
//                    @Override
//                    public void accept(Disposable disposable) throws Exception {
//                        showDialog();
//                    }
//                })
//                .subscribe(new Consumer<Object>() {
//                    @Override
//                    public void accept(Object o) throws Exception {
//                        dismissDialog();
//                        //保存账号密码
//                        model.saveUserName(userName.get());
//                        model.savePassword(password.get());
//                        //进入DemoActivity页面
//                        startActivity(DemoActivity.class);
//                        //关闭页面
//                        finish();
//                    }
//                }));

    }

    public void luzhLogin() {
        if(!StringUtils.isTrimEmpty(PublicParms.userName)){
            model.saveUserName(PublicParms.userName);
            model.savePassword(PublicParms.userPwd);

            loginBook(PublicParms.userName,PublicParms.userPwd);
        }
    }
    public void initToken(){
        if(!StringUtils.isTrimEmpty(model.getToken())){
            PublicParms.token = model.getToken();
            Log.e("token",PublicParms.token);
            //进入DemoActivity页面
            startActivity(MainActivity.class);
//            startActivity(DemoActivity.class);
            //关闭页面
            finish();
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
    }
}
