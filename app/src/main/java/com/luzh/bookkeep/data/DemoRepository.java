package com.luzh.bookkeep.data;

import com.luzh.bookkeep.data.source.HttpDataSource;
import com.luzh.bookkeep.data.source.LocalDataSource;
import com.luzh.bookkeep.entity.DemoEntity;
import com.luzh.bookkeep.javabean.JavaBean;
import com.luzh.bookkeep.javabean.LoginBean;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.reactivex.Observable;
import me.luzh.mvvmhabit.base.BaseModel;
import me.luzh.mvvmhabit.http.BaseResponse;

/**
 * MVVM的Model层，统一模块的数据仓库，包含网络数据和本地数据（一个应用可以有多个Repositor）
 * Created by goldze on 2019/3/26.
 */
public class DemoRepository extends BaseModel implements HttpDataSource, LocalDataSource {
    private volatile static DemoRepository INSTANCE = null;
    private final HttpDataSource mHttpDataSource;

    private final LocalDataSource mLocalDataSource;

    private DemoRepository(@NonNull HttpDataSource httpDataSource,
                           @NonNull LocalDataSource localDataSource) {
        this.mHttpDataSource = httpDataSource;
        this.mLocalDataSource = localDataSource;
    }

    public static DemoRepository getInstance(HttpDataSource httpDataSource,
                                             LocalDataSource localDataSource) {
        if (INSTANCE == null) {
            synchronized (DemoRepository.class) {
                if (INSTANCE == null) {
                    INSTANCE = new DemoRepository(httpDataSource, localDataSource);
                }
            }
        }
        return INSTANCE;
    }

    @VisibleForTesting
    public static void destroyInstance() {
        INSTANCE = null;
    }


    @Override
    public Observable<Object> login() {
        return mHttpDataSource.login();
    }

    @Override
    public Observable<DemoEntity> loadMore() {
        return mHttpDataSource.loadMore();
    }

    @Override
    public Observable<BaseResponse<DemoEntity>> demoGet() {
        return mHttpDataSource.demoGet();
    }

    @Override
    public Observable<BaseResponse<DemoEntity>> demoPost(String catalog) {
        return mHttpDataSource.demoPost(catalog);
    }

    @Override
    public Observable<BaseResponse<LoginBean>> login(String username, String password) {
        return mHttpDataSource.login(username, password);
    }

    @Override
    public Observable<BaseResponse<String>> register(String username, String password) {
        return mHttpDataSource.register(username, password);
    }

    @Override
    public Observable<BaseResponse<String>> qiNiuGet(String luzh) {
        return mHttpDataSource.qiNiuGet(luzh);
    }

    @Override
    public Observable<BaseResponse<JavaBean>> savephoto(String img, String luzh) {
        return mHttpDataSource.savephoto(img, luzh);
    }

    @Override
    public void saveUserName(String userName) {
        mLocalDataSource.saveUserName(userName);
    }

    @Override
    public void savePassword(String password) {
        mLocalDataSource.savePassword(password);
    }

    @Override
    public String getUserName() {
        return mLocalDataSource.getUserName();
    }

    @Override
    public String getPassword() {
        return mLocalDataSource.getPassword();
    }
    @Override
    public void saveToken(String token) {
        mLocalDataSource.saveToken(token);
    }

    @Override
    public String getToken() {
        return mLocalDataSource.getToken();
    }

}
