package x0;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface.Builder;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;
import jeb.synthetic.TWR;
import w0.g;
import w0.h;

public class p extends o {
    public final Class g;
    public final Constructor h;
    public final Method i;
    public final Method j;
    public final Method k;
    public final Method l;
    public final Method m;

    public p() {
        super();
        Method method4;
        Method method3;
        Method method2;
        Method method1;
        Method method0;
        Constructor constructor0;
        Class class0 = null;
        try {
            Class class1 = Class.forName("android.graphics.FontFamily");
            constructor0 = class1.getConstructor(null);
            method0 = p.n(class1);
            method1 = class1.getMethod("addFontFromBuffer", ByteBuffer.class, Integer.TYPE, FontVariationAxis[].class, Integer.TYPE, Integer.TYPE);
            method2 = class1.getMethod("freeze", null);
            method3 = class1.getMethod("abortCreation", null);
            method4 = this.o(class1);
            class0 = class1;
        }
        catch(ClassNotFoundException | NoSuchMethodException classNotFoundException0) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class " + classNotFoundException0.getClass().getName(), classNotFoundException0);
            method4 = null;
            constructor0 = null;
            method0 = null;
            method1 = null;
            method2 = null;
            method3 = null;
        }
        this.g = class0;
        this.h = constructor0;
        this.i = method0;
        this.j = method1;
        this.k = method2;
        this.l = method3;
        this.m = method4;
    }

    @Override  // x0.o
    public Typeface b(Context context0, Typeface typeface0, int v, boolean z) {
        Typeface typeface1 = null;
        try {
            typeface1 = A.a(typeface0, v, z);
        }
        catch(RuntimeException unused_ex) {
        }
        return typeface1 == null ? super.b(context0, typeface0, v, z) : typeface1;
    }

    @Override  // x0.o
    public Typeface createFromFontFamilyFilesResourceEntry(Context context0, g g0, Resources resources0, int v) {
        if(!this.l()) {
            return super.createFromFontFamilyFilesResourceEntry(context0, g0, resources0, v);
        }
        Object object0 = this.m();
        if(object0 == null) {
            return null;
        }
        h[] arr_h = g0.getEntries();
        for(int v1 = 0; v1 < arr_h.length; ++v1) {
            h h0 = arr_h[v1];
            if(!this.i(context0, object0, h0.getFileName(), h0.getTtcIndex(), h0.getWeight(), ((int)h0.isItalic()), FontVariationAxis.fromFontVariationSettings(h0.getVariationSettings()))) {
                this.h(object0);
                return null;
            }
        }
        return this.k(object0) ? this.j(object0) : null;
    }

    @Override  // x0.o
    public Typeface createFromFontInfo(Context context0, CancellationSignal cancellationSignal0, D0.p[] arr_p, int v) {
        boolean z1;
        Typeface typeface0;
        if(arr_p.length < 1) {
            return null;
        }
        if(!this.l()) {
            D0.p p0 = this.d(v, arr_p);
            ContentResolver contentResolver0 = context0.getContentResolver();
            try {
                ParcelFileDescriptor parcelFileDescriptor0 = contentResolver0.openFileDescriptor(p0.getUri(), "r", cancellationSignal0);
                if(parcelFileDescriptor0 == null) {
                    return null;
                }
                try {
                    typeface0 = new Typeface.Builder(parcelFileDescriptor0.getFileDescriptor()).setWeight(p0.getWeight()).setItalic(p0.isItalic()).build();
                }
                catch(Throwable throwable0) {
                    TWR.safeClose$NT(parcelFileDescriptor0, throwable0);
                    throw throwable0;
                }
                parcelFileDescriptor0.close();
                return typeface0;
            }
            catch(IOException unused_ex) {
                return null;
            }
        }
        Map map0 = x.readFontInfoIntoByteBuffer(context0, arr_p, cancellationSignal0);
        Object object0 = this.m();
        if(object0 == null) {
            return null;
        }
        boolean z = false;
        for(int v1 = 0; v1 < arr_p.length; ++v1) {
            D0.p p1 = arr_p[v1];
            ByteBuffer byteBuffer0 = (ByteBuffer)map0.get(p1.getUri());
            if(byteBuffer0 != null) {
                try {
                    z1 = ((Boolean)this.j.invoke(object0, byteBuffer0, p1.getTtcIndex(), 0, p1.getWeight(), ((int)p1.isItalic()))).booleanValue();
                }
                catch(IllegalAccessException | InvocationTargetException unused_ex) {
                    z1 = false;
                }
                if(!z1) {
                    this.h(object0);
                    return null;
                }
                z = true;
            }
        }
        if(!z) {
            this.h(object0);
            return null;
        }
        if(!this.k(object0)) {
            return null;
        }
        Typeface typeface1 = this.j(object0);
        return typeface1 == null ? null : Typeface.create(typeface1, v);
    }

    @Override  // x0.w
    public Typeface createFromResourcesFontFile(Context context0, Resources resources0, int v, String s, int v1) {
        if(!this.l()) {
            return super.createFromResourcesFontFile(context0, resources0, v, s, v1);
        }
        Object object0 = this.m();
        if(object0 == null) {
            return null;
        }
        if(!this.i(context0, object0, s, 0, -1, -1, null)) {
            this.h(object0);
            return null;
        }
        return this.k(object0) ? this.j(object0) : null;
    }

    public final void h(Object object0) {
        try {
            this.l.invoke(object0, null);
        }
        catch(IllegalAccessException | InvocationTargetException unused_ex) {
        }
    }

    public final boolean i(Context context0, Object object0, String s, int v, int v1, int v2, FontVariationAxis[] arr_fontVariationAxis) {
        try {
            Object[] arr_object = {context0.getAssets(), s, 0, Boolean.FALSE, v, v1, v2, arr_fontVariationAxis};
            return ((Boolean)this.i.invoke(object0, arr_object)).booleanValue();
        }
        catch(IllegalAccessException | InvocationTargetException unused_ex) {
            return false;
        }
    }

    public Typeface j(Object object0) {
        try {
            Object object1 = Array.newInstance(this.g, 1);
            Array.set(object1, 0, object0);
            return (Typeface)this.m.invoke(null, object1, -1, -1);
        }
        catch(IllegalAccessException | InvocationTargetException unused_ex) {
            return null;
        }
    }

    public final boolean k(Object object0) {
        try {
            return ((Boolean)this.k.invoke(object0, null)).booleanValue();
        }
        catch(IllegalAccessException | InvocationTargetException unused_ex) {
            return false;
        }
    }

    public final boolean l() {
        Method method0 = this.i;
        if(method0 == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return method0 != null;
    }

    public final Object m() {
        try {
            return this.h.newInstance(null);
        }
        catch(IllegalAccessException | InstantiationException | InvocationTargetException unused_ex) {
            return null;
        }
    }

    public static Method n(Class class0) {
        return class0.getMethod("addFontFromAssetManager", AssetManager.class, String.class, Integer.TYPE, Boolean.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, FontVariationAxis[].class);
    }

    public Method o(Class class0) {
        Class[] arr_class = {Array.newInstance(class0, 1).getClass(), Integer.TYPE, Integer.TYPE};
        Method method0 = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", arr_class);
        method0.setAccessible(true);
        return method0;
    }
}

