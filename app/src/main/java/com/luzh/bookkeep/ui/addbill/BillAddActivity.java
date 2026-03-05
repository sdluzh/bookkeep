package com.luzh.bookkeep.ui.addbill;

import android.Manifest;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;

import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import androidx.lifecycle.ViewModelProviders;

import com.google.android.material.tabs.TabLayout;
import com.luzh.bookkeep.app.AppApplication;
import com.luzh.bookkeep.app.AppViewModelFactory;
import com.luzh.bookkeep.databinding.ActivityAccountAddBinding;
import com.luzh.bookkeep.ui.addbill.adapter.BillAddAdapter;
import com.luzh.bookkeep.utils.BitmapUtils;
import com.luzh.bookkeep.utils.CameraUtil;
import com.luzh.bookkeep.utils.WatermarkUtils;
import com.luzh.bookkeep.BR;
import com.luzh.bookkeep.R;
import com.lxj.xpopup.XPopup;
import com.tbruyelle.rxpermissions2.RxPermissions;

import java.io.File;

import id.zelory.compressor.Compressor;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import me.luzh.mvvmhabit.base.BaseActivity;
import me.luzh.mvvmhabit.utils.ToastUtils;
import me.luzh.mvvmhabit.utils.Utils;

public class BillAddActivity extends BaseActivity<ActivityAccountAddBinding, BillAddViewModel> {


    final RxPermissions rxPermissions = new RxPermissions(this);

    private Uri mImageUri;
    private String imagePath;

    private Bitmap bm;


    @Override
    public int initContentView(Bundle savedInstanceState) {
        return R.layout.activity_account_add;
    }

    @Override
    public int initVariableId() {
        return BR.viewModel;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 强制竖屏
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        // 设置 Toolbar
        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(false);
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }
    }

    @Override
    public BillAddViewModel initViewModel() {
        //使用自定义的ViewModelFactory来创建ViewModel
        AppViewModelFactory factory = AppViewModelFactory.getInstance(AppApplication.getInstance());
        return ViewModelProviders.of(this, factory).get(BillAddViewModel.class);
    }

    @Override
    public void initData() {
        // 使用 TabLayout 和 ViewPager 相关联
        viewModel.bindActivityContext(BillAddActivity.this, this);
        binding.tabs.setupWithViewPager(binding.viewPager);
        binding.viewPager.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(binding.tabs));
        //给ViewPager设置adapter
        binding.setAdapter(new BillAddAdapter());

    }

    @Override
    public void initViewObservable() {
        super.initViewObservable();

        viewModel.uc.shotEvent.observe(this, v -> {
            new XPopup.Builder(this)
                    .asBottomList("请选择拍照方式", new String[]{"相机", "相册"},
                            (position, text) -> {
                                if (position == 0) {
                                    toShoot(v);
                                } else {
                                    album(v);
                                }

                            })
                    .show();

        });
    }


    public void toShoot(int code) {
        rxPermissions.request(Manifest.permission.CAMERA)
                .subscribe(v -> {
                    if (v) {
                        mImageUri = null;
                        imagePath = null;
                        Intent takePhotoIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                        if (takePhotoIntent.resolveActivity(getPackageManager()) != null) {
                            File imageFile = CameraUtil.createImageFile();//创建用来保存照片的文件
                            imagePath = imageFile.getAbsolutePath();
                            if (imageFile != null) {
                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                                    /*7.0以上要通过FileProvider将File转化为Uri*/
                                    /**
                                     * 7.0 调用系统相机拍照不再允许使用Uri方式，应该替换为FileProvider
                                     * 并且这样可以解决MIUI系统上拍照返回size为0的情况
                                     */
                                    mImageUri = FileProvider.getUriForFile(this, getApplicationContext().getPackageName() + ".fileProvider", imageFile);

                                } else {
                                    /*7.0以下则直接使用Uri的fromFile方法将File转化为Uri*/
                                    mImageUri = Uri.fromFile(imageFile);
                                }

                                takePhotoIntent.putExtra(MediaStore.EXTRA_OUTPUT, mImageUri);//将用于输出的文件Uri传递给相机
                                startActivityForResult(takePhotoIntent, code);//打开相机
                            }
                        }
                    } else
                        ToastUtils.showShort("请给予相机权限");
                });
    }

    public void album(int code) {
        rxPermissions.request(Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.READ_EXTERNAL_STORAGE)
                .subscribe(v -> {
                    if (v) {
                        mImageUri = null;
                        imagePath = null;
                        Intent intent = new Intent();
                        intent.setAction(Intent.ACTION_PICK);//Pick an item from the data
                        intent.setType("image/*");//从所有图片中进行选择
                        startActivityForResult(intent, code);
                    } else
                        ToastUtils.showShort("请给予存储权限");
                });

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            if (data != null && data.getData() != null) {
                mImageUri = data.getData();
                imagePath = CameraUtil.getFileWithUri(mImageUri, this).getAbsolutePath();
            }
            if (mImageUri == null) {
                ToastUtils.showShort("拍摄失败");
                return;
            }

            System.out.println("777777-----");

            switch (requestCode) {
                case BillAddViewModel.CAMERA_REQUEST_ONE:
                    viewModel.itemViewModelSetString(true,imagePath);
                    break;
            }

            orderPhotoHandle(requestCode,mImageUri);


        } else {
        }

    }

    private void orderPhotoHandle(int reCode, Uri imageUri) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {


                    bm = WatermarkUtils.addWater(
                            imageUri,
                            imagePath,
                             "",
                             "",
                             "",
                            "",//司机姓名
                            "",//整车照
                            BillAddActivity.this
                    );

                    String pathName = Utils.getContext().getExternalFilesDir(Environment.DIRECTORY_PICTURES) + "/" + System.currentTimeMillis() + ".jpg";
                    BitmapUtils.saveBitmap(BillAddActivity.this, bm, pathName);
                    viewModel.itemViewModelSetString(true,pathName);

                    new Compressor(BillAddActivity.this)
                            .compressToFileAsFlowable(new File(pathName))
                            .subscribeOn(Schedulers.io())
                            .observeOn(AndroidSchedulers.mainThread())
                            .subscribe(file -> {
                                viewModel.qiNiuGet(file, reCode, imageUri,"2");//1luzh 2 jjsos
                            }, throwable -> {
                                throwable.printStackTrace();
                            });


                    if (bm != null && !bm.isRecycled()) {
                        bm.recycle();
                    }
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }).start();
    }

}