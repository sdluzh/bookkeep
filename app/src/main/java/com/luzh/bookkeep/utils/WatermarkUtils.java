package com.luzh.bookkeep.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.media.ExifInterface;
import android.net.Uri;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import me.luzh.mvvmhabit.utils.Utils;


public class WatermarkUtils {
    public static int getBitmapTextSize(Bitmap bitmap) {


        // 获取图片的宽和高
        int textSize;
        // 获取图片的宽和高
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        //以分辨率为1920*1080为基准，计算宽高比值
        float ratioWidth;
        float ratioHeight;
        if (width > height) {
            ratioWidth = (float) width / 1920;
            ratioHeight = (float) height / 1080;
        } else {
            ratioWidth = (float) width / 1080;
            ratioHeight = (float) height / 1920;
        }
        float ratioMetrics = Math.min(ratioWidth, ratioHeight);
//        if (ratioMetrics < 2) {
//            ratioMetrics = 2;
//        }
        //计算字体大小
        textSize = Math.round(38 * ratioMetrics);

        return textSize;
    }

    public static Bitmap addWater(Uri uri, String path, String address, String lng, String lat, String realName, String imgType, Context context) {
        String str_time = "";
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date curDate = new Date(System.currentTimeMillis());
        str_time = formatter.format(curDate);


        //旋转方向
        Bitmap bitmap = null;
        try {
            try {
                if(path != null){
                    int degree = getBitmapDegree(path);
                    if (degree == 0) {
                        bitmap = BitmapFactory.decodeStream(Utils.getContext().getContentResolver().openInputStream(uri));
                    } else{
                        bitmap = rotateBitmapByDegree(BitmapFactory.decodeStream(Utils.getContext().getContentResolver().openInputStream(uri)),
                                degree);
                    }
                }else{
                    bitmap = BitmapFactory.decodeStream(Utils.getContext().getContentResolver().openInputStream(uri));
                }
            }catch (Exception e){
                e.printStackTrace();
                bitmap = BitmapFactory.decodeStream(Utils.getContext().getContentResolver().openInputStream(uri));
            }

            int textSize = getBitmapTextSize(bitmap);
            TextPaint paint = new TextPaint(Paint.ANTI_ALIAS_FLAG);
            paint.setTextSize(textSize);
            paint.setColor(Color.RED);
            paint.setTypeface(Typeface.createFromAsset(context.getAssets(),"fonts/微软雅黑.ttf"));
            paint.setDither(true);//获取更清晰的图像采样
            paint.setFilterBitmap(true);//过滤一些
            paint.setShadowLayer(12, 3, 3, Color.BLACK);
//            bitmap = drawTextToBitmap(bitmap, "NO:" + orderId + "  " + str_time, address, paint, textSize);
//            bitmap = drawTextBottomBitmap(bitmap, address, "NO:" + orderId + "  " + str_time, paint, textSize);
//            bitmap = drawTextRightBitmap(bitmap, address,  str_time + "" /* + timeStr*/,"救援师傅:"+realName ,"lng:"+lng+"; lat:"+lat,imgType, paint, textSize);
//            bitmap = drawTextBottomBitmap(bitmap, address,  str_time,"救援师傅:"+realName ,"lng:"+lng+"; lat:"+lat,imgType, paint, textSize);
            bitmap = drawTextBottomBitmap(bitmap,   str_time,address,""+realName ,"",imgType, paint, textSize);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }


        return bitmap;
    }


    public static Bitmap addWaterBatterRecord(Uri uri, String path, String address, String lng, String lat, String realName, String imgType, Context context) {
        String str_time = "";
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date curDate = new Date(System.currentTimeMillis());
        str_time = formatter.format(curDate);


        //旋转方向
        Bitmap bitmap = null;
        try {
            try {
                if(path != null){
                    int degree = getBitmapDegree(path);
                    if (degree == 0) {
                        bitmap = BitmapFactory.decodeStream(Utils.getContext().getContentResolver().openInputStream(uri));
                    } else{
                        bitmap = rotateBitmapByDegree(BitmapFactory.decodeStream(Utils.getContext().getContentResolver().openInputStream(uri)),
                                degree);
                    }
                }else{
                    bitmap = BitmapFactory.decodeStream(Utils.getContext().getContentResolver().openInputStream(uri));
                }
            }catch (Exception e){
                e.printStackTrace();
                bitmap = BitmapFactory.decodeStream(Utils.getContext().getContentResolver().openInputStream(uri));
            }

            int textSize = getBitmapTextSize(bitmap);
            TextPaint paint = new TextPaint(Paint.ANTI_ALIAS_FLAG);
            paint.setTextSize(textSize);
            paint.setColor(Color.RED);
            paint.setTypeface(Typeface.createFromAsset(context.getAssets(),"fonts/微软雅黑.ttf"));
            paint.setDither(true);//获取更清晰的图像采样
            paint.setFilterBitmap(true);//过滤一些
            paint.setShadowLayer(12, 3, 3, Color.BLACK);
//            bitmap = drawTextToBitmap(bitmap, "NO:" + orderId + "  " + str_time, address, paint, textSize);
//            bitmap = drawTextBottomBitmap(bitmap, address, "NO:" + orderId + "  " + str_time, paint, textSize);
            bitmap = drawTextRightBitmap(bitmap,   address ,str_time,"师傅:"+realName ,"lng:"+lng+"; lat:"+lat,imgType, paint, textSize);
//            bitmap = drawTextBottomBitmap(bitmap, address,  str_time,"师傅:"+realName ,"lng:"+lng+"; lat:"+lat,imgType, paint, textSize);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }


        return bitmap;
    }




    public static Bitmap addWater(File file, String address, String lng, String lat, String realName, String imgType, Context context) {
        String str_time = "";
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date curDate = new Date(System.currentTimeMillis());
        str_time = formatter.format(curDate);

        //旋转方向
        Bitmap bitmap = BitmapFactory.decodeFile(file.getAbsolutePath());;
        try {
//            try {
//                if(path != null){
//                    int degree = getBitmapDegree(path);
//                    if (degree == 0) {
//                        bitmap = BitmapFactory.decodeStream(Utils.getContext().getContentResolver().openInputStream(uri));
//                    } else{
//                        bitmap = rotateBitmapByDegree(BitmapFactory.decodeStream(Utils.getContext().getContentResolver().openInputStream(uri)),
//                                degree);
//                    }
//                }else{
//                    bitmap = BitmapFactory.decodeStream(Utils.getContext().getContentResolver().openInputStream(uri));
//                }
//            }catch (Exception e){
//                e.printStackTrace();
//                bitmap = BitmapFactory.decodeStream(Utils.getContext().getContentResolver().openInputStream(uri));
//            }

            int textSize = getBitmapTextSize(bitmap);
            TextPaint paint = new TextPaint(Paint.ANTI_ALIAS_FLAG);
            paint.setTextSize(textSize);
            paint.setColor(Color.RED);
            paint.setTypeface(Typeface.createFromAsset(context.getAssets(),"fonts/微软雅黑.ttf"));
            paint.setDither(true);//获取更清晰的图像采样
            paint.setFilterBitmap(true);//过滤一些
            paint.setShadowLayer(12, 3, 3, Color.BLACK);
//            bitmap = drawTextToBitmap(bitmap, "NO:" + orderId + "  " + str_time, address, paint, textSize);
//            bitmap = drawTextBottomBitmap(bitmap, address, "NO:" + orderId + "  " + str_time, paint, textSize);
            bitmap = drawTextRightBitmap(bitmap, address,  str_time + "" /* + timeStr*/,"救援师傅:"+realName ,"lng:"+lng+"; lat:"+lat,imgType, paint, textSize);
//            bitmap = drawTextBottomBitmap(bitmap, address,  str_time,"救援师傅:"+realName ,"lng:"+lng+"; lat:"+lat,imgType, paint, textSize);
        } catch (Exception e) {
            e.printStackTrace();
        }


        return bitmap;
    }


    public static Bitmap drawTextToBitmap(Bitmap bitmap, String text, String text2, TextPaint paint, int padding) {
        Bitmap.Config bitmapConfig = bitmap.getConfig();
        if (bitmapConfig == null) {
            bitmapConfig = Bitmap.Config.ARGB_8888;
        }
        bitmap = bitmap.copy(bitmapConfig, true);
        StaticLayout sl = new StaticLayout(text, paint, bitmap.getWidth() - (padding * 2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        StaticLayout sl2 = new StaticLayout(text2, paint, bitmap.getWidth() - (padding * 2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        Rect bounds = new Rect();
        paint.getTextBounds(text, 0, text.length(), bounds);
        Canvas canvas = new Canvas(bitmap);
        canvas.drawBitmap(bitmap, 0, 0, null);
        canvas.translate(padding, padding);
        sl.draw(canvas);
        canvas.translate(0, padding + bounds.height());
        sl2.draw(canvas);
        return bitmap;
    }

    public static Bitmap drawTextBottomBitmap(Bitmap bitmap, String text, String text2, TextPaint paint, int padding) {
        Bitmap.Config bitmapConfig = bitmap.getConfig();
        if (bitmapConfig == null) {
            bitmapConfig = Bitmap.Config.ARGB_8888;
        }
        bitmap = bitmap.copy(bitmapConfig, true);
        StaticLayout sl = new StaticLayout(text, paint, bitmap.getWidth() - (padding * 2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        Canvas canvas = new Canvas(bitmap);
        canvas.drawBitmap(bitmap, 0, 0, null);
        Rect bounds = new Rect();
        paint.getTextBounds(text, 0, text.length(), bounds);
        if (bitmap.getWidth() > bounds.width() + padding) {
            canvas.translate(bitmap.getWidth() - bounds.width() - padding, bitmap.getHeight() - padding - sl.getHeight());
        } else
            canvas.translate(padding, bitmap.getHeight() - padding - sl.getHeight());
        sl.draw(canvas);
        Canvas canvas2 = new Canvas(bitmap);
        canvas2.drawBitmap(bitmap, 0, 0, null);
        StaticLayout sl2 = new StaticLayout(text2, paint, bitmap.getWidth() - (padding * 2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        paint.getTextBounds(text2, 0, text2.length(), bounds);
        canvas2.translate(canvas2.getWidth() - bounds.width() - padding, (bitmap.getHeight() + bounds.height()) - (padding + padding + sl2.getHeight() + sl.getHeight()));
        sl2.draw(canvas2);
        return bitmap;
    }

    public static Bitmap drawTextBottomBitmap(Bitmap bitmap, String text, String text2, String text3, String text4, String text5 ,TextPaint paint, int padding) {
        Bitmap.Config bitmapConfig = bitmap.getConfig();
        if (bitmapConfig == null) {
            bitmapConfig = Bitmap.Config.ARGB_8888;
        }
        bitmap = bitmap.copy(bitmapConfig, true);
        Rect bounds = new Rect();


        /////1
        Canvas canvas = new Canvas(bitmap);
        canvas.drawBitmap(bitmap, 0, 0, null);
        StaticLayout sl = new StaticLayout(text, paint, bitmap.getWidth() - (padding * 2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        paint.getTextBounds(text, 0, text.length(), bounds);
        if (bitmap.getWidth() > bounds.width() + padding) {
            canvas.translate(bitmap.getWidth() - bounds.width() - padding, /*sl3.getHeight() + sl4.getHeight()+sl2.getHeight()+sl5.getHeight()*/bitmap.getHeight() - sl.getHeight() - padding);
        } else
            canvas.translate(padding, /*sl3.getHeight() + sl4.getHeight()+sl2.getHeight()+sl5.getHeight()*/bitmap.getHeight());
        sl.draw(canvas);


        /////2
        Canvas canvas2 = new Canvas(bitmap);
        canvas2.drawBitmap(bitmap, 0, 0, null);
        StaticLayout sl2 = new StaticLayout(text2, paint, bitmap.getWidth() - (padding * 2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        paint.getTextBounds(text2, 0, text2.length(), bounds);
        canvas2.translate(canvas2.getWidth() - bounds.width() - padding,  /*sl3.getHeight() + sl4.getHeight()+sl5.getHeight()*/bitmap.getHeight()- sl.getHeight()-sl2.getHeight() - padding);
        sl2.draw(canvas2);



        ///////3
        Canvas canvas4 = new Canvas(bitmap);
        canvas4.drawBitmap(bitmap, 0, 0, null);
        StaticLayout sl4 = new StaticLayout(text4, paint, bitmap.getWidth() - (padding * 2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        paint.getTextBounds(text4, 0, text4.length(), bounds);
        canvas4.translate(bitmap.getWidth() - bounds.width() - padding,    bitmap.getHeight()- sl.getHeight() - sl2.getHeight() - sl4.getHeight() - padding);
        sl4.draw(canvas4);

        //////4
        Canvas canvas3 = new Canvas(bitmap);
        canvas3.drawBitmap(bitmap, 0, 0, null);
        StaticLayout sl3 = new StaticLayout(text3, paint, bitmap.getWidth() - (padding * 2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        paint.getTextBounds(text3, 0, text3.length(), bounds);
        canvas3.translate(bitmap.getWidth() - bounds.width() - padding, bitmap.getHeight()- sl.getHeight() - sl2.getHeight() - sl3.getHeight() -sl4.getHeight() - padding);
        sl3.draw(canvas3);



        /////5
        Canvas canvas5 = new Canvas(bitmap);
        canvas5.drawBitmap(bitmap, 0, 0, null);
//        String text6 = "jiujiu   "+ text5;
        String text6 = ""+ text5;
        StaticLayout sl5 = new StaticLayout(text6, paint, bitmap.getWidth() - (padding * 2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        paint.getTextBounds(text6, 0, text6.length(), bounds);
        canvas5.translate(bitmap.getWidth() - bounds.width() - padding,    bitmap.getHeight()- sl.getHeight() - sl2.getHeight()-sl3.getHeight() - sl4.getHeight() - sl5.getHeight() - padding);
        sl5.draw(canvas5);

        return bitmap;
    }

    public static Bitmap drawTextRightBitmap(Bitmap bitmap, String text, String text2, String text3, String text4, String text5 ,TextPaint paint, int padding) {
        Bitmap.Config bitmapConfig = bitmap.getConfig();
        if (bitmapConfig == null) {
            bitmapConfig = Bitmap.Config.ARGB_8888;
        }
        bitmap = bitmap.copy(bitmapConfig, true);
        Rect bounds = new Rect();

        Canvas canvas5 = new Canvas(bitmap);
        canvas5.drawBitmap(bitmap, 0, 0, null);
        String text6 = "jiujiu   "+ text5;
        StaticLayout sl5 = new StaticLayout(text6, paint, bitmap.getWidth() - (padding * 2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        paint.getTextBounds(text6, 0, text6.length(), bounds);
        canvas5.translate(bitmap.getWidth() - bounds.width() - padding,    0);
        sl5.draw(canvas5);

        Canvas canvas3 = new Canvas(bitmap);
        canvas3.drawBitmap(bitmap, 0, 0, null);
        StaticLayout sl3 = new StaticLayout(text3, paint, bitmap.getWidth() - (padding * 2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        paint.getTextBounds(text3, 0, text3.length(), bounds);
        canvas3.translate(bitmap.getWidth() - bounds.width() - padding, sl5.getHeight());
        sl3.draw(canvas3);

        Canvas canvas4 = new Canvas(bitmap);
        canvas4.drawBitmap(bitmap, 0, 0, null);
        StaticLayout sl4 = new StaticLayout(text4, paint, bitmap.getWidth() - (padding * 2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        paint.getTextBounds(text4, 0, text4.length(), bounds);
        canvas4.translate(bitmap.getWidth() - bounds.width() - padding,    sl3.getHeight()+sl5.getHeight());
        sl4.draw(canvas4);



        Canvas canvas2 = new Canvas(bitmap);
        canvas2.drawBitmap(bitmap, 0, 0, null);
        StaticLayout sl2 = new StaticLayout(text2, paint, bitmap.getWidth() - (padding * 2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        paint.getTextBounds(text2, 0, text2.length(), bounds);
        canvas2.translate(canvas2.getWidth() - bounds.width() - padding,  sl3.getHeight() + sl4.getHeight()+sl5.getHeight());
        sl2.draw(canvas2);

        Canvas canvas = new Canvas(bitmap);
        canvas.drawBitmap(bitmap, 0, 0, null);
        StaticLayout sl = new StaticLayout(text, paint, bitmap.getWidth() - (padding * 2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        paint.getTextBounds(text, 0, text.length(), bounds);
        if (bitmap.getWidth() > bounds.width() + padding) {
            canvas.translate(bitmap.getWidth() - bounds.width() - padding, sl3.getHeight() + sl4.getHeight()+sl2.getHeight()+sl5.getHeight());
        } else
            canvas.translate(padding, sl3.getHeight() + sl4.getHeight()+sl2.getHeight()+sl5.getHeight());
        sl.draw(canvas);
        return bitmap;
    }

    /**
     * 获取图片的旋转角度
     *
     * @param path 图片绝对路径
     * @return 图片的旋转角度
     */
    public static int getBitmapDegree(String path) {
        int degree = 0;
        try {
            // 从指定路径下读取图片，并获取其EXIF信息
            ExifInterface exifInterface = new ExifInterface(path);
            // 获取图片的旋转信息
            int orientation = exifInterface.getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL);
            switch (orientation) {
                case ExifInterface.ORIENTATION_ROTATE_90:
                    degree = 90;
                    break;
                case ExifInterface.ORIENTATION_ROTATE_180:
                    degree = 180;
                    break;
                case ExifInterface.ORIENTATION_ROTATE_270:
                    degree = 270;
                    break;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return degree;
    }

    /**
     * 将图片按照指定的角度进行旋转
     *
     * @param bitmap 需要旋转的图片
     * @param degree 指定的旋转角度
     * @return 旋转后的图片
     */
    public static Bitmap rotateBitmapByDegree(Bitmap bitmap, int degree) {
        // 根据旋转角度，生成旋转矩阵
        Matrix matrix = new Matrix();
        matrix.postRotate(degree);
        // 将原始图片按照旋转矩阵进行旋转，并得到新的图片
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }
}
