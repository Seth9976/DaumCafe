package x0;

import D0.p;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;
import w0.g;
import w0.h;

public abstract class w {
    public final ConcurrentHashMap a;

    public w() {
        super();
        this.a = new ConcurrentHashMap();
    }

    public Typeface a(Context context0, InputStream inputStream0) {
        Typeface typeface0;
        File file0 = x.getTempFile(context0);
        if(file0 == null) {
            return null;
        }
        try {
            if(x.copyToFile(file0, inputStream0)) {
                typeface0 = Typeface.createFromFile(file0.getPath());
                goto label_11;
            }
            goto label_13;
        }
        catch(RuntimeException unused_ex) {
            file0.delete();
            return null;
        }
        catch(Throwable throwable0) {
            file0.delete();
            throw throwable0;
        }
    label_11:
        file0.delete();
        return typeface0;
    label_13:
        file0.delete();
        return null;
    }

    public Typeface b(Context context0, Typeface typeface0, int v, boolean z) {
        Typeface typeface1 = null;
        try {
            typeface1 = y.a(this, context0, typeface0, v, z);
        }
        catch(RuntimeException unused_ex) {
        }
        return typeface1 == null ? typeface0 : typeface1;
    }

    public static Object c(Object[] arr_object, int v, boolean z, v v1) {
        Object object0 = null;
        int v2 = 0x7FFFFFFF;
        for(int v3 = 0; v3 < arr_object.length; ++v3) {
            Object object1 = arr_object[v3];
            int v4 = Math.abs(v1.getWeight(object1) - v) * 2 + (v1.isItalic(object1) == z ? 0 : 1);
            if(object0 == null || v2 > v4) {
                object0 = object1;
                v2 = v4;
            }
        }
        return object0;
    }

    public Typeface createFromFontFamilyFilesResourceEntry(Context context0, g g0, Resources resources0, int v) {
        h h0 = (h)w.c(g0.getEntries(), ((v & 1) == 0 ? 400 : 700), (v & 2) != 0, new t());  // 初始化器: Ljava/lang/Object;-><init>()V
        if(h0 == null) {
            return null;
        }
        Typeface typeface0 = n.createFromResourcesFontFile(context0, resources0, h0.getResourceId(), h0.getFileName(), 0, v);
        long v1 = w.e(typeface0);
        if(v1 != 0L) {
            this.a.put(v1, g0);
        }
        return typeface0;
    }

    public Typeface createFromFontInfo(Context context0, CancellationSignal cancellationSignal0, p[] arr_p, int v) {
        Typeface typeface0;
        InputStream inputStream0;
        if(arr_p.length < 1) {
            return null;
        }
        p p0 = this.d(v, arr_p);
        try {
            inputStream0 = null;
            inputStream0 = context0.getContentResolver().openInputStream(p0.getUri());
            typeface0 = this.a(context0, inputStream0);
        }
        catch(IOException unused_ex) {
            x.closeQuietly(inputStream0);
            return null;
        }
        catch(Throwable throwable0) {
            x.closeQuietly(inputStream0);
            throw throwable0;
        }
        x.closeQuietly(inputStream0);
        return typeface0;
    }

    public Typeface createFromResourcesFontFile(Context context0, Resources resources0, int v, String s, int v1) {
        Typeface typeface0;
        File file0 = x.getTempFile(context0);
        if(file0 == null) {
            return null;
        }
        try {
            if(x.copyToFile(file0, resources0, v)) {
                typeface0 = Typeface.createFromFile(file0.getPath());
                goto label_11;
            }
            goto label_13;
        }
        catch(RuntimeException unused_ex) {
            file0.delete();
            return null;
        }
        catch(Throwable throwable0) {
            file0.delete();
            throw throwable0;
        }
    label_11:
        file0.delete();
        return typeface0;
    label_13:
        file0.delete();
        return null;
    }

    public p d(int v, p[] arr_p) {
        s s0 = new s();  // 初始化器: Ljava/lang/Object;-><init>()V
        int v1 = (v & 1) == 0 ? 400 : 700;
        return (v & 2) == 0 ? ((p)w.c(arr_p, v1, false, s0)) : ((p)w.c(arr_p, v1, true, s0));
    }

    public static long e(Typeface typeface0) {
        if(typeface0 == null) {
            return 0L;
        }
        try {
            Field field0 = Typeface.class.getDeclaredField("native_instance");
            field0.setAccessible(true);
            return ((Number)field0.get(typeface0)).longValue();
        }
        catch(NoSuchFieldException noSuchFieldException0) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", noSuchFieldException0);
            return 0L;
        }
        catch(IllegalAccessException illegalAccessException0) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", illegalAccessException0);
            return 0L;
        }
    }
}

