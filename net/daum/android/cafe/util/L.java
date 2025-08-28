package net.daum.android.cafe.util;

import android.content.Context;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.Locale;

public final class l {
    public l() {
        super();
    }

    public static int calculateFilterQuality(Context context0, Bitmap bitmap0) {
        if(l.hasValidBitmap(bitmap0)) {
            int v = bitmap0.getWidth();
            int v1 = bitmap0.getHeight();
            M m0 = z0.getDeviceSize(context0);
            int v2 = v / m0.getWidth();
            int v3 = v1 / m0.getHeight();
            if((v <= 0x800 || v1 <= 0x800) && v2 < 2 && v3 < 2) {
                return v <= 0x800 && v1 <= 0x800 && v2 < 1 && v3 < 1 ? 0x5F : 90;
            }
            return 80;
        }
        return 0x5F;
    }

    public static Bitmap cropBitmapForCenterSquare(Bitmap bitmap0, int v) {
        Bitmap bitmap1;
        int v1 = bitmap0.getWidth();
        int v2 = bitmap0.getHeight();
        if(v == v1 && v == v2) {
            return bitmap0;
        }
        int v3 = Math.min(v1, v2);
        int v4 = v1 - v3;
        int v5 = v2 - v3;
        Matrix matrix0 = new Matrix();
        float f = ((float)v) / ((float)v3);
        matrix0.setScale(f, f);
        try {
            bitmap1 = Bitmap.createBitmap(bitmap0, (v4 == 0 ? 0 : v4 / 2), (v5 == 0 ? 0 : v5 / 2), v3, v3, matrix0, true);
        }
        catch(Throwable throwable0) {
            bitmap0.recycle();
            throw throwable0;
        }
        if(bitmap1 != bitmap0) {
            bitmap0.recycle();
        }
        return bitmap1;
    }

    public static Bitmap cropCenterBitmap(Bitmap bitmap0, int v, int v1) {
        if(bitmap0 == null) {
            return null;
        }
        int v2 = 0;
        int v3 = bitmap0.getWidth();
        int v4 = bitmap0.getHeight();
        if(v3 < v && v4 < v1) {
            return bitmap0;
        }
        int v5 = v3 <= v ? 0 : (v3 - v) / 2;
        if(v4 > v1) {
            v2 = (v4 - v1) / 2;
        }
        if(v > v3) {
            v = v3;
        }
        if(v1 > v4) {
            v1 = v4;
        }
        return Bitmap.createBitmap(bitmap0, v5, v2, v, v1);
    }

    public static int getBitmapSize(Bitmap bitmap0) {
        int v = bitmap0.getRowBytes();
        return bitmap0.getHeight() * v;
    }

    public static boolean hasValidBitmap(Bitmap bitmap0) {
        return bitmap0 != null && !bitmap0.isRecycled();
    }

    public static boolean isRecycledBitmap(Bitmap bitmap0) {
        return bitmap0 != null && bitmap0.isRecycled();
    }

    public static void recycle(Bitmap bitmap0) {
        if(bitmap0 != null) {
            bitmap0.recycle();
        }
    }

    public static Bitmap resize(Bitmap bitmap0, int v) {
        if(bitmap0 == null) {
            return null;
        }
        int v1 = bitmap0.getWidth();
        int v2 = bitmap0.getHeight();
        return v1 <= v2 ? Bitmap.createScaledBitmap(bitmap0, ((int)(((float)v1) * (((float)v) / ((float)v2)))), v, true) : Bitmap.createScaledBitmap(bitmap0, v, ((int)(((float)v2) * (((float)v) / ((float)v1)))), true);
    }

    public static Bitmap resizeKeepRatio(Bitmap bitmap0, int v) {
        if(bitmap0 == null) {
            return null;
        }
        int v1 = bitmap0.getWidth();
        int v2 = bitmap0.getHeight();
        if(v1 > v2) {
            return v <= v1 ? Bitmap.createScaledBitmap(bitmap0, v1, v2, true) : Bitmap.createScaledBitmap(bitmap0, v, ((int)(((float)v2) * (((float)v) / ((float)v1)))), true);
        }
        return v <= v2 ? Bitmap.createScaledBitmap(bitmap0, v1, v2, true) : Bitmap.createScaledBitmap(bitmap0, ((int)(((float)v1) * (((float)v) / ((float)v2)))), v, true);
    }

    public static Bitmap roundedCorner(Context context0, Bitmap bitmap0, int v, int v1, int v2, boolean z, boolean z1, boolean z2, boolean z3) {
        Bitmap bitmap1 = Bitmap.createBitmap(v1, v2, Bitmap.Config.ARGB_8888);
        Canvas canvas0 = new Canvas(bitmap1);
        float f = context0.getResources().getDisplayMetrics().density;
        Paint paint0 = new Paint();
        RectF rectF0 = new RectF(new Rect(0, 0, v1, v2));
        float f1 = f * ((float)v1);
        paint0.setAntiAlias(true);
        canvas0.drawARGB(0, 0, 0, 0);
        paint0.setColor(0xFF424242);
        canvas0.drawRoundRect(rectF0, f1, f1, paint0);
        if(z) {
            canvas0.drawRect(0.0f, 0.0f, ((float)(v1 / 2)), ((float)(v2 / 2)), paint0);
        }
        if(z1) {
            canvas0.drawRect(((float)(v1 / 2)), 0.0f, ((float)v1), ((float)(v2 / 2)), paint0);
        }
        if(z2) {
            canvas0.drawRect(0.0f, ((float)(v2 / 2)), ((float)(v1 / 2)), ((float)v2), paint0);
        }
        if(z3) {
            canvas0.drawRect(((float)(v1 / 2)), ((float)(v2 / 2)), ((float)v1), ((float)v2), paint0);
        }
        paint0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas0.drawBitmap(bitmap0, 0.0f, 0.0f, paint0);
        return bitmap1;
    }

    public static String toString(Bitmap bitmap0) {
        Locale locale0 = Locale.getDefault();
        Integer integer0 = bitmap0.getGenerationId();
        Integer integer1 = bitmap0.getWidth();
        Integer integer2 = bitmap0.getHeight();
        Bitmap.Config bitmap$Config0 = bitmap0.getConfig();
        Integer integer3 = bitmap0.getDensity();
        String s = bitmap0.isMutable() ? "M" : "_";
        return bitmap0.isRecycled() ? String.format(locale0, "%d:%dx%dx%s@%d(%s,%s)", integer0, integer1, integer2, bitmap$Config0, integer3, s, "R") : String.format(locale0, "%d:%dx%dx%s@%d(%s,%s)", integer0, integer1, integer2, bitmap$Config0, integer3, s, "_");
    }
}

