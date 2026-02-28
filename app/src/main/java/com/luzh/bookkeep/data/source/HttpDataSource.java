package com.luzh.bookkeep.data.source;

import com.luzh.bookkeep.entity.DemoEntity;
import com.luzh.bookkeep.javabean.JavaBean;
import com.luzh.bookkeep.javabean.LoginBean;

import io.reactivex.Observable;
import me.luzh.mvvmhabit.http.BaseResponse;

/**
 * Created by goldze on 2019/3/26.
 */
public interface HttpDataSource {
    //模拟登录
    Observable<Object> login();

    //模拟上拉加载
    Observable<DemoEntity> loadMore();

    Observable<BaseResponse<DemoEntity>> demoGet();

    Observable<BaseResponse<DemoEntity>> demoPost(String catalog);


    Observable<BaseResponse<LoginBean>> login(String username, String password);
    Observable<BaseResponse<String>> register(String username, String password);

    Observable<BaseResponse<String>> qiNiuGet(String luzh);
    Observable<BaseResponse<JavaBean>> savephoto(String img, String luzh);


}
