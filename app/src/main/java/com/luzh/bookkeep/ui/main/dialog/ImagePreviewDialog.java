package com.luzh.bookkeep.ui.main.dialog;


import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.FileProvider;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.luzh.bookkeep.R;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

/**
 * 图片预览弹窗
 */
public class ImagePreviewDialog {

    private Context context;
    private String imageUrl;
    private Dialog dialog;
    private Bitmap currentBitmap;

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
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            View view = LayoutInflater.from(context).inflate(R.layout.dialog_image_preview, null);
            
            ImageView ivPreview = view.findViewById(R.id.ivPreview);
            ProgressBar progressBar = view.findViewById(R.id.progressBar);
            Button btnSave = view.findViewById(R.id.btnSave);
            Button btnShare = view.findViewById(R.id.btnShare);
            ImageView btnClose = view.findViewById(R.id.btnClose);
            
            progressBar.setVisibility(View.VISIBLE);
            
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
                            if (resource instanceof android.graphics.drawable.BitmapDrawable) {
                                currentBitmap = ((android.graphics.drawable.BitmapDrawable) resource).getBitmap();
                            }
                            return false;
                        }
                    })
                    .into(ivPreview);
            
            btnClose.setOnClickListener(v -> dismiss());
            
            btnSave.setOnClickListener(v -> saveImage());
            
            btnShare.setOnClickListener(v -> shareImage());
            
            ivPreview.setOnClickListener(v -> dismiss());
            
            builder.setView(view);
            dialog = builder.create();
            dialog.show();
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(context, "图片加载失败", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * 保存图片到本地
     */
    private void saveImage() {
        if (currentBitmap == null) {
            Toast.makeText(context, "图片还未加载完成", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            File picturesDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
            File bookkeepDir = new File(picturesDir, "BookKeep");
            
            if (!bookkeepDir.exists()) {
                bookkeepDir.mkdirs();
            }
            
            String fileName = "BILL_" + System.currentTimeMillis() + ".jpg";
            File imageFile = new File(bookkeepDir, fileName);
            
            OutputStream os = new FileOutputStream(imageFile);
            currentBitmap.compress(Bitmap.CompressFormat.JPEG, 90, os);
            os.flush();
            os.close();
            
            // 通知系统相册更新
            Intent mediaScanIntent = new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE);
            Uri contentUri = Uri.fromFile(imageFile);
            mediaScanIntent.setData(contentUri);
            context.sendBroadcast(mediaScanIntent);
            
            Toast.makeText(context, "图片已保存到：" + imageFile.getAbsolutePath(), Toast.LENGTH_LONG).show();
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(context, "保存失败：" + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * 分享图片
     */
    private void shareImage() {
        if (currentBitmap == null) {
            Toast.makeText(context, "图片还未加载完成", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            File cacheDir = new File(context.getCacheDir(), "shared_images");
            if (!cacheDir.exists()) {
                cacheDir.mkdirs();
            }
            
            String fileName = "SHARE_" + System.currentTimeMillis() + ".jpg";
            File imageFile = new File(cacheDir, fileName);
            
            OutputStream os = new FileOutputStream(imageFile);
            currentBitmap.compress(Bitmap.CompressFormat.JPEG, 90, os);
            os.flush();
            os.close();
            
            Uri imageUri = FileProvider.getUriForFile(
                context, 
                context.getPackageName() + ".fileProvider", 
                imageFile
            );
            
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("image/*");
            shareIntent.putExtra(Intent.EXTRA_STREAM, imageUri);
            shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            
            context.startActivity(Intent.createChooser(shareIntent, "分享图片到"));
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(context, "分享失败：" + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * 关闭对话框
     */
    public void dismiss() {
        if (dialog != null && dialog.isShowing()) {
            dialog.dismiss();
        }
        
        // 不再手动回收 Bitmap，让系统和 Glide 自动管理内存
        // 避免 Canvas 尝试使用已回收的 Bitmap 导致崩溃
        currentBitmap = null;
    }
}

