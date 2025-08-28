package vb;

import W7.d;
import X0.h;
import android.content.Context;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import androidx.compose.animation.j0;
import bc.a;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.s0;
import kotlin.io.c;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import kotlin.text.T;

public final class b {
    public static final int $stable = 8;
    public final Context a;

    public b(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.a = context0;
    }

    public static int a(String s) {
        h h0;
        try {
            h0 = new h(s);
        }
        catch(IOException iOException0) {
            a.d(iOException0.toString(), new Object[0]);
            h0 = null;
        }
        if(h0 != null) {
            switch(h0.getAttributeInt("Orientation", 1)) {
                case 3: {
                    return 180;
                }
                case 6: {
                    return 90;
                }
                case 8: {
                    return 270;
                }
                default: {
                    return 0;
                }
            }
        }
        return 0;
    }

    public static boolean b(String s) {
        Locale locale0 = Locale.getDefault();
        A.checkNotNullExpressionValue(locale0, "getDefault(...)");
        String s1 = s.toLowerCase(locale0);
        A.checkNotNullExpressionValue(s1, "toLowerCase(...)");
        if(!N.endsWith$default(s1, ".heif", false, 2, null)) {
            Locale locale1 = Locale.getDefault();
            A.checkNotNullExpressionValue(locale1, "getDefault(...)");
            String s2 = s.toLowerCase(locale1);
            A.checkNotNullExpressionValue(s2, "toLowerCase(...)");
            return N.endsWith$default(s2, ".heic", false, 2, null);
        }
        return true;
    }

    public static Bitmap c(Bitmap bitmap0, int v) {
        if(v != 0) {
            int v1 = bitmap0.getWidth();
            int v2 = bitmap0.getHeight();
            Matrix matrix0 = new Matrix();
            matrix0.setRotate(((float)v), ((float)bitmap0.getWidth()) / 2.0f, ((float)bitmap0.getHeight()) / 2.0f);
            bitmap0 = Bitmap.createBitmap(bitmap0, 0, 0, v1, v2, matrix0, true);
            A.checkNotNull(bitmap0);
        }
        return bitmap0;
    }

    public final String copyFileWithoutResize(Context context0, String s) {
        FileInputStream fileInputStream1;
        FileOutputStream fileOutputStream0;
        String s1;
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "url");
        if(b.b(s)) {
            FileInputStream fileInputStream0 = new FileInputStream(new File(s));
            int v = b.a(s);
            BufferedInputStream bufferedInputStream0 = new BufferedInputStream(fileInputStream0);
            bufferedInputStream0.mark(bufferedInputStream0.available());
            BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
            bitmapFactory$Options0.inJustDecodeBounds = false;
            bitmapFactory$Options0.inPreferredConfig = Bitmap.Config.ARGB_8888;
            Bitmap bitmap0 = BitmapFactory.decodeStream(bufferedInputStream0, null, bitmapFactory$Options0);
            A.checkNotNull(bitmap0);
            bufferedInputStream0.close();
            s1 = b.d(context0, b.c(bitmap0, v), s, false);
        }
        else {
            File file0 = new File(s);
            String s2 = file0.getName();
            A.checkNotNullExpressionValue(s2, "getName(...)");
            try {
                fileOutputStream0 = context0.openFileOutput(s2, 0);
                A.checkNotNullExpressionValue(fileOutputStream0, "openFileOutput(...)");
                fileInputStream1 = new FileInputStream(file0);
            }
            catch(Exception unused_ex) {
                goto label_28;
            }
            try {
                kotlin.io.b.copyTo$default(fileInputStream1, fileOutputStream0, 0, 2, null);
                goto label_26;
            }
            catch(Throwable throwable0) {
                try {
                    c.closeFinally(fileInputStream1, throwable0);
                    throw throwable0;
                label_26:
                    c.closeFinally(fileInputStream1, null);
                }
                catch(Exception unused_ex) {
                    goto label_28;
                }
            }
            s = j0.p(context0.getFilesDir().getAbsolutePath(), "/", s2);
        label_28:
            s1 = s;
        }
        try {
            h h0 = new h(s1);
            String s3 = h0.getAttribute("GPSLatitude");
            if(s3 != null && s3.length() != 0) {
                h0.setAttribute("GPSLatitude", "0/1,0/1,0/1000");
            }
            String s4 = h0.getAttribute("GPSLongitude");
            if(s4 != null && s4.length() != 0) {
                h0.setAttribute("GPSLongitude", "0/1,0/1,0/1000");
            }
            h0.saveAttributes();
        }
        catch(Exception unused_ex) {
        }
        return s1;
    }

    public static String d(Context context0, Bitmap bitmap0, String s, boolean z) {
        String s1 = new File(s).getName();
        A.checkNotNull(s1);
        String s2 = (String)s0.lastOrNull(T.split$default(s1, new String[]{"."}, false, 0, 6, null));
        if(s2 == null) {
            s2 = "jpg";
        }
        if(z) {
            s1 = androidx.compose.ui.contentcapture.a.D("resized_", N.replace$default(s1, "." + s2, ".jpg", false, 4, null));
        }
        else if(b.b(s)) {
            s1 = j0.p(s2, "_", N.replace$default(s1, "." + s2, ".jpg", false, 4, null));
        }
        try {
            FileOutputStream fileOutputStream0 = context0.openFileOutput(s1, 0);
            A.checkNotNullExpressionValue(fileOutputStream0, "openFileOutput(...)");
            bitmap0.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream0);
            return j0.p(context0.getFilesDir().getAbsolutePath(), "/", s1);
        }
        catch(Exception unused_ex) {
            return s;
        }
    }

    public final String getScaledBitmapPath(String s, int v) {
        int v7;
        A.checkNotNullParameter(s, "url");
        Context context0 = this.a;
        if(v == 0) {
            return this.copyFileWithoutResize(context0, s);
        }
        File file0 = new File(s);
        if(!file0.exists()) {
            return s;
        }
        FileInputStream fileInputStream0 = new FileInputStream(file0);
        BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
        bitmapFactory$Options0.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(s, bitmapFactory$Options0);
        Pair pair0 = new Pair(bitmapFactory$Options0.outWidth, bitmapFactory$Options0.outHeight);
        int v1 = b.a(s);
        int v2 = ((Number)pair0.getFirst()).intValue();
        int v3 = ((Number)pair0.getSecond()).intValue();
        if(v1 == 90 || v1 == 270) {
            int v4 = v3;
            v3 = v2;
            v2 = v4;
        }
        if(v2 > v) {
            float f = ((float)v3) / ((float)v2) * ((float)v);
            BufferedInputStream bufferedInputStream0 = new BufferedInputStream(fileInputStream0);
            bufferedInputStream0.mark(bufferedInputStream0.available());
            BitmapFactory.Options bitmapFactory$Options1 = new BitmapFactory.Options();
            int v5 = ((Number)pair0.getFirst()).intValue();
            int v6 = ((Number)pair0.getSecond()).intValue();
            if(v5 > v || v6 > ((int)f)) {
                for(v7 = 1; v5 / 2 / v7 > v && v6 / 2 / v7 > ((int)f); v7 *= 2) {
                }
            }
            else {
                v7 = 1;
            }
            bitmapFactory$Options1.inSampleSize = v7;
            bitmapFactory$Options1.inJustDecodeBounds = false;
            bitmapFactory$Options1.inPreferredConfig = Bitmap.Config.ARGB_8888;
            Bitmap bitmap0 = BitmapFactory.decodeStream(bufferedInputStream0, null, bitmapFactory$Options1);
            A.checkNotNull(bitmap0);
            bufferedInputStream0.close();
            Bitmap bitmap1 = b.c(bitmap0, v1);
            int v8 = d.roundToInt(f);
            if(v > 0 && v8 > 0) {
                bitmap1 = Bitmap.createScaledBitmap(bitmap1, v, v8, true);
                A.checkNotNull(bitmap1);
            }
            return b.d(context0, bitmap1, s, true);
        }
        return this.copyFileWithoutResize(context0, s);
    }
}

