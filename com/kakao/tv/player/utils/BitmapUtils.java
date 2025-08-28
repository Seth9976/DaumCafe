package com.kakao.tv.player.utils;

import W7.d;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader.TileMode;
import android.graphics.drawable.Drawable;
import com.kakao.tv.player.KakaoTVSDK;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import u0.h;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001E\u0010\u0005\u001A\u00020\u00062\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\b\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\nJ\u0012\u0010\u000B\u001A\u0004\u0018\u00010\u00062\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006J&\u0010\f\u001A\u00020\u00062\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\n2\u0006\u0010\r\u001A\u00020\n2\u0006\u0010\u000E\u001A\u00020\nJ\u001A\u0010\u000F\u001A\u0004\u0018\u00010\u00062\b\u0010\u0007\u001A\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001A\u00020\u0011R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/kakao/tv/player/utils/BitmapUtils;", "", "()V", "maskPaint", "Landroid/graphics/Paint;", "applyBitmapMask", "Landroid/graphics/Bitmap;", "source", "dest", "maskId", "", "bitmapCircle", "bitmapMask", "outWidth", "outHeight", "bitmapRoundedRect", "radius", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class BitmapUtils {
    public static final BitmapUtils INSTANCE;
    private static final Paint maskPaint;

    static {
        BitmapUtils.INSTANCE = new BitmapUtils();
        Paint paint0 = new Paint();
        paint0.setAntiAlias(true);
        paint0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        BitmapUtils.maskPaint = paint0;
    }

    private BitmapUtils() {
        super();
    }

    public final Bitmap applyBitmapMask(Bitmap bitmap0, Bitmap bitmap1, int v) {
        A.checkNotNullParameter(bitmap0, "source");
        A.checkNotNullParameter(bitmap1, "dest");
        Drawable drawable0 = h.getDrawable(KakaoTVSDK.getApplicationContext(), v);
        Canvas canvas0 = new Canvas(bitmap1);
        if(drawable0 != null) {
            drawable0.setBounds(0, 0, bitmap1.getWidth(), bitmap1.getHeight());
        }
        if(drawable0 != null) {
            drawable0.draw(canvas0);
        }
        canvas0.drawBitmap(bitmap0, new Rect(0, 0, bitmap0.getWidth(), bitmap0.getHeight()), new Rect(0, 0, bitmap1.getWidth(), bitmap1.getHeight()), BitmapUtils.maskPaint);
        return bitmap1;
    }

    public final Bitmap bitmapCircle(Bitmap bitmap0) {
        if(bitmap0 != null) {
            int v = Math.min(bitmap0.getWidth(), bitmap0.getHeight());
            Bitmap bitmap1 = Bitmap.createBitmap(bitmap0, d.roundToInt(((float)(bitmap0.getWidth() - v)) * 0.5f), d.roundToInt(((float)(bitmap0.getHeight() - v)) * 0.5f), v, v);
            A.checkNotNullExpressionValue(bitmap1, "scaleBitmap");
            Bitmap bitmap2 = Bitmap.createBitmap(bitmap1.getWidth(), bitmap1.getHeight(), Bitmap.Config.ARGB_8888);
            if(!A.areEqual(bitmap1, bitmap0)) {
                bitmap0.recycle();
            }
            Rect rect0 = new Rect(0, 0, bitmap1.getWidth(), bitmap1.getHeight());
            Paint paint0 = new Paint();
            paint0.setAntiAlias(true);
            paint0.setColor(-1);
            float f = ((float)bitmap1.getWidth()) * 0.5f;
            float f1 = ((float)bitmap1.getHeight()) * 0.5f;
            Canvas canvas0 = new Canvas(bitmap2);
            canvas0.drawColor(0, PorterDuff.Mode.CLEAR);
            canvas0.drawCircle(f, f1, f, paint0);
            paint0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas0.drawBitmap(bitmap1, rect0, rect0, paint0);
            bitmap1.recycle();
            return bitmap2;
        }
        return null;
    }

    public final Bitmap bitmapMask(Bitmap bitmap0, int v, int v1, int v2) {
        A.checkNotNullParameter(bitmap0, "source");
        Bitmap bitmap1 = Bitmap.createBitmap(v1, v2, Bitmap.Config.ARGB_8888);
        A.checkNotNullExpressionValue(bitmap1, "result");
        this.applyBitmapMask(bitmap0, bitmap1, v);
        bitmap0.recycle();
        return bitmap1;
    }

    public final Bitmap bitmapRoundedRect(Bitmap bitmap0, float f) {
        if(bitmap0 != null) {
            int v = bitmap0.getWidth();
            int v1 = bitmap0.getHeight();
            Bitmap bitmap1 = Bitmap.createBitmap(v, v1, Bitmap.Config.ARGB_8888);
            Canvas canvas0 = new Canvas(bitmap1);
            canvas0.drawColor(0, PorterDuff.Mode.CLEAR);
            Paint paint0 = new Paint();
            paint0.setShader(new BitmapShader(bitmap0, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP));
            paint0.setAntiAlias(true);
            canvas0.drawARGB(0, 0, 0, 0);
            canvas0.drawRoundRect(new RectF(0.0f, 0.0f, ((float)v), ((float)v1)), f, f, paint0);
            return bitmap1;
        }
        return null;
    }
}

