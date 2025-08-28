package x0;

import D0.p;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import jeb.synthetic.TWR;
import w0.g;
import w0.h;

public abstract class o extends w {
    public static Class b = null;
    public static Constructor c = null;
    public static Method d = null;
    public static Method e = null;
    public static boolean f = false;

    @Override  // x0.w
    public Typeface b(Context context0, Typeface typeface0, int v, boolean z) {
        Typeface typeface1 = null;
        try {
            typeface1 = z.b(typeface0, v, z);
        }
        catch(RuntimeException unused_ex) {
        }
        return typeface1 == null ? super.b(context0, typeface0, v, z) : typeface1;
    }

    @Override  // x0.w
    public Typeface createFromFontFamilyFilesResourceEntry(Context context0, g g0, Resources resources0, int v) {
        Object object0;
        o.g();
        try {
            object0 = o.c.newInstance(null);
        }
        catch(IllegalAccessException | InstantiationException | InvocationTargetException illegalAccessException0) {
            throw new RuntimeException(illegalAccessException0);
        }
        h[] arr_h = g0.getEntries();
        int v1 = 0;
        while(v1 < arr_h.length) {
            h h0 = arr_h[v1];
            File file0 = x.getTempFile(context0);
            if(file0 == null) {
                return null;
            }
            try {
                if(!x.copyToFile(file0, resources0, h0.getResourceId())) {
                    goto label_25;
                }
                if(!o.f(h0.isItalic(), file0.getPath(), h0.getWeight(), object0)) {
                    goto label_20;
                }
                goto label_22;
            }
            catch(RuntimeException unused_ex) {
                file0.delete();
                return null;
            }
            catch(Throwable throwable0) {
                file0.delete();
                throw throwable0;
            }
        label_20:
            file0.delete();
            return null;
        label_22:
            file0.delete();
            ++v1;
            continue;
        label_25:
            file0.delete();
            return null;
        }
        o.g();
        try {
            Object object1 = Array.newInstance(o.b, 1);
            Array.set(object1, 0, object0);
            return (Typeface)o.e.invoke(null, object1);
        }
        catch(IllegalAccessException | InvocationTargetException illegalAccessException1) {
            throw new RuntimeException(illegalAccessException1);
        }
    }

    @Override  // x0.w
    public Typeface createFromFontInfo(Context context0, CancellationSignal cancellationSignal0, p[] arr_p, int v) {
        Typeface typeface1;
        FileInputStream fileInputStream0;
        Typeface typeface0;
        File file0;
        ParcelFileDescriptor parcelFileDescriptor0;
        if(arr_p.length < 1) {
            return null;
        }
        p p0 = this.d(v, arr_p);
        ContentResolver contentResolver0 = context0.getContentResolver();
        try {
            parcelFileDescriptor0 = contentResolver0.openFileDescriptor(p0.getUri(), "r", cancellationSignal0);
        }
        catch(IOException unused_ex) {
            return null;
        }
        if(parcelFileDescriptor0 == null) {
            return null;
        }
        try {
            try {
                String s = Os.readlink(("/proc/self/fd/" + parcelFileDescriptor0.getFd()));
                file0 = null;
                if(OsConstants.S_ISREG(Os.stat(s).st_mode)) {
                    file0 = new File(s);
                }
            }
            catch(ErrnoException unused_ex) {
            }
            if(file0 != null && file0.canRead()) {
                typeface0 = Typeface.createFromFile(file0);
                goto label_13;
            }
            goto label_15;
        }
        catch(Throwable throwable0) {
            goto label_24;
        }
        try {
        label_13:
            parcelFileDescriptor0.close();
            return typeface0;
        }
        catch(IOException unused_ex) {
            return null;
        }
        try {
        label_15:
            fileInputStream0 = new FileInputStream(parcelFileDescriptor0.getFileDescriptor());
        }
        catch(Throwable throwable0) {
            goto label_24;
        }
        try {
            typeface1 = this.a(context0, fileInputStream0);
            goto label_21;
        }
        catch(Throwable throwable1) {
            try {
                TWR.safeClose$NT(fileInputStream0, throwable1);
                throw throwable1;
            label_21:
                fileInputStream0.close();
                goto label_26;
            }
            catch(Throwable throwable0) {
            }
        }
        try {
        label_24:
            TWR.safeClose$NT(parcelFileDescriptor0, throwable0);
            throw throwable0;
        label_26:
            parcelFileDescriptor0.close();
            return typeface1;
        }
        catch(IOException unused_ex) {
            return null;
        }
    }

    public static boolean f(boolean z, String s, int v, Object object0) {
        o.g();
        try {
            return ((Boolean)o.d.invoke(object0, s, v, Boolean.valueOf(z))).booleanValue();
        }
        catch(IllegalAccessException | InvocationTargetException illegalAccessException0) {
            throw new RuntimeException(illegalAccessException0);
        }
    }

    public static void g() {
        Method method1;
        Method method0;
        Class class0;
        Constructor constructor0;
        if(o.f) {
            return;
        }
        try {
            o.f = true;
            constructor0 = null;
            class0 = Class.forName("android.graphics.FontFamily");
            Constructor constructor1 = class0.getConstructor(null);
            method0 = class0.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            Class[] arr_class = {Array.newInstance(class0, 1).getClass()};
            method1 = Typeface.class.getMethod("createFromFamiliesWithDefault", arr_class);
            constructor0 = constructor1;
        }
        catch(ClassNotFoundException | NoSuchMethodException classNotFoundException0) {
            Log.e("TypefaceCompatApi21Impl", classNotFoundException0.getClass().getName(), classNotFoundException0);
            method1 = null;
            class0 = null;
            method0 = null;
        }
        o.c = constructor0;
        o.b = class0;
        o.d = method0;
        o.e = method1;
    }
}

