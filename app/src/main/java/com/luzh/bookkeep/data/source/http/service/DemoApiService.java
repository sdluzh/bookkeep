package com.luzh.bookkeep.data.source.http.service;

import com.luzh.bookkeep.entity.DemoEntity;
import com.luzh.bookkeep.javabean.JavaBean;
import com.luzh.bookkeep.javabean.LoginBean;

import io.reactivex.Observable;
import me.luzh.mvvmhabit.http.BaseResponse;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/**
 * Created by goldze on 2017/6/15.
 */

public interface DemoApiService {
    @GET("action/apiv2/banner?catalog=1")
    Observable<BaseResponse<DemoEntity>> demoGet();

    @FormUrlEncoded
    @POST("action/apiv2/banner")
    Observable<BaseResponse<DemoEntity>> demoPost(@Field("catalog") String catalog);

    @FormUrlEncoded
    @POST("luzh/login")
    Observable<BaseResponse<LoginBean>> login(@Field("username") String username, @Field("password") String password);

    @FormUrlEncoded
    @POST("luzh/register")
    Observable<BaseResponse<String>> register(@Field("username") String username, @Field("password") String password);

    @GET("v3/luzhqiniu")
    Observable<BaseResponse<String>> qiNiuGet(@Query("luzh") String luzh);

    @FormUrlEncoded
    @POST("luzh/savephoto")
    Observable<BaseResponse<JavaBean>> savephoto(@Field("img") String img, @Field("luzh") String luzh);

}
