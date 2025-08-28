package x0;

import android.graphics.Typeface;
import android.util.Log;
import android.util.SparseArray;
import androidx.collection.G;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public abstract class z {
    public static final Field a;
    public static final Method b;
    public static final Method c;
    public static final Constructor d;
    public static final G e;
    public static final Object f;

    static {
        Constructor constructor0;
        Method method1;
        Method method0;
        Field field0;
        try {
            field0 = Typeface.class.getDeclaredField("native_instance");
            Class class0 = Long.TYPE;
            Class class1 = Integer.TYPE;
            method0 = Typeface.class.getDeclaredMethod("nativeCreateFromTypeface", class0, class1);
            method0.setAccessible(true);
            method1 = Typeface.class.getDeclaredMethod("nativeCreateWeightAlias", class0, class1);
            method1.setAccessible(true);
            constructor0 = Typeface.class.getDeclaredConstructor(class0);
            constructor0.setAccessible(true);
        }
        catch(NoSuchFieldException | NoSuchMethodException noSuchFieldException0) {
            Log.e("WeightTypeface", noSuchFieldException0.getClass().getName(), noSuchFieldException0);
            field0 = null;
            constructor0 = null;
            method0 = null;
            method1 = null;
        }
        z.a = field0;
        z.b = method0;
        z.c = method1;
        z.d = constructor0;
        z.e = new G(3);
        z.f = new Object();
    }

    public static Typeface a(long v) {
        try {
            return (Typeface)z.d.newInstance(v);
        }
        catch(IllegalAccessException | InstantiationException | InvocationTargetException unused_ex) {
            return null;
        }
    }

    public static Typeface b(Typeface typeface0, int v, boolean z) {
        Typeface typeface2;
        long v3;
        Typeface typeface1;
        long v2;
        Field field0 = z.a;
        if(field0 != null) {
            int v1 = v << 1 | z;
            Object object0 = z.f;
            __monitor_enter(object0);
            try {
                try {
                    v2 = field0.getLong(typeface0);
                }
                catch(IllegalAccessException illegalAccessException0) {
                    throw new RuntimeException(illegalAccessException0);
                }
                G g0 = z.e;
                SparseArray sparseArray0 = (SparseArray)g0.get(v2);
                if(sparseArray0 == null) {
                    sparseArray0 = new SparseArray(4);
                    g0.put(v2, sparseArray0);
                    goto label_17;
                }
                typeface1 = (Typeface)sparseArray0.get(v1);
                if(typeface1 == null) {
                label_17:
                    if(z == typeface0.isItalic()) {
                        try {
                            v3 = (long)(((Long)z.c.invoke(null, v2, v)));
                        }
                        catch(IllegalAccessException illegalAccessException1) {
                            throw new RuntimeException(illegalAccessException1);
                        }
                        catch(InvocationTargetException invocationTargetException0) {
                            throw new RuntimeException(invocationTargetException0);
                        }
                        typeface2 = z.a(v3);
                    }
                    else {
                        typeface2 = z.a(z.c(v2, v, z));
                    }
                    sparseArray0.put(v1, typeface2);
                    goto label_32;
                }
                goto label_34;
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
        label_32:
            __monitor_exit(object0);
            return typeface2;
        label_34:
            __monitor_exit(object0);
            return typeface1;
        }
        return null;
    }

    public static long c(long v, int v1, boolean z) {
        try {
            Long long0 = (Long)z.b.invoke(null, v, ((int)(z ? 2 : 0)));
            long0.longValue();
            return (long)(((Long)z.c.invoke(null, long0, v1)));
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new RuntimeException(illegalAccessException0);
        }
        catch(InvocationTargetException invocationTargetException0) {
            throw new RuntimeException(invocationTargetException0);
        }
    }
}

