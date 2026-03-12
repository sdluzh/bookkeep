package com.luzh.bookkeep.ui.main.dialog;


import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.luzh.bookkeep.R;

/**
 * 图片预览弹窗
 */
public class ImagePreviewDialog {

    private Context context;
    private String imageUrl;
    private Dialog dialog;

    public ImagePreviewDialog(@NonNull Context context, String imageUrl) {
        this.context = context;
        this.imageUrl = imageUrl;
    }

    /**
     * 显示图片预览对话框
     */
    public void show() {
        if (context == null || imageUrl == null || imageUrl.isEmpty()) {
            return;
        }

        try {
            // 创建 AlertDialog Builder
            AlertDialog.Builder builder = new AlertDialog.Builder(context);

            // 加载自定义布局
            View view = LayoutInflater.from(context).inflate(R.layout.dialog_image_preview, null);
            
            // 初始化视图
            ImageView ivPreview = view.findViewById(R.id.ivPreview);
            ProgressBar progressBar = view.findViewById(R.id.progressBar);
            Button btnSave = view.findViewById(R.id.btnSave);
            Button btnShare = view.findViewById(R.id.btnShare);
            ImageView btnClose = view.findViewById(R.id.btnClose);
            
            // 显示进度条
            progressBar.setVisibility(View.VISIBLE);
            
            // 加载图片
            Glide.with(context)
                    .load(imageUrl)
                    .placeholder(R.mipmap.ic_launcher)
                    .error(R.mipmap.ic_launcher)
                    .listener(new RequestListener<android.graphics.drawable.Drawable>() {
                        @Override
                        public boolean onLoadFailed(com.bumptech.glide.load.engine.GlideException e, Object model, Target<android.graphics.drawable.Drawable> target, boolean isFirstResource) {
                            progressBar.setVisibility(View.GONE);
                            Toast.makeText(context, "图片加载失败", Toast.LENGTH_SHORT).show();
                            return false;
                        }

                        @Override
                        public boolean onResourceReady(android.graphics.drawable.Drawable resource, Object model, Target<android.graphics.drawable.Drawable> target, com.bumptech.glide.load.DataSource dataSource, boolean isFirstResource) {
                            progressBar.setVisibility(View.GONE);
                            return false;
                        }
                    })
                    .into(ivPreview);
            
            // 关闭按钮点击事件
            btnClose.setOnClickListener(v -> dismiss());
            
            // 保存图片按钮
            btnSave.setOnClickListener(v -> {
                Toast.makeText(context, "图片保存功能开发中", Toast.LENGTH_SHORT).show();
            });
            
            // 分享图片按钮
            btnShare.setOnClickListener(v -> {
                Toast.makeText(context, "图片分享功能开发中", Toast.LENGTH_SHORT).show();
            });
            
            // 点击图片关闭
            ivPreview.setOnClickListener(v -> dismiss());
            
            // 设置视图并创建对话框
            builder.setView(view);
            dialog = builder.create();
            dialog.show();
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(context, "图片加载失败", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * 关闭对话框
     */
    public void dismiss() {
        if (dialog != null && dialog.isShowing()) {
            dialog.dismiss();
        }
    }
}

