package x0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.Log;
import android.util.SparseArray;
import androidx.collection.G;
import java.lang.reflect.Field;
import w0.g;
import w0.h;

public abstract class y {
    public static final Field a;
    public static final G b;
    public static final Object c;

    static {
        Field field0;
        try {
            field0 = Typeface.class.getDeclaredField("native_instance");
            field0.setAccessible(true);
        }
        catch(Exception exception0) {
            Log.e("WeightTypeface", exception0.getClass().getName(), exception0);
            field0 = null;
        }
        y.a = field0;
        y.b = new G(3);
        y.c = new Object();
    }

    public static Typeface a(w w0, Context context0, Typeface typeface0, int v, boolean z) {
        Typeface typeface2;
        long v2;
        Field field0 = y.a;
        Typeface typeface1 = null;
        if(field0 != null) {
            int v1 = v << 1 | z;
            Object object0 = y.c;
            __monitor_enter(object0);
            try {
                try {
                    v2 = ((Number)field0.get(typeface0)).longValue();
                }
                catch(IllegalAccessException illegalAccessException0) {
                    throw new RuntimeException(illegalAccessException0);
                }
                G g0 = y.b;
                SparseArray sparseArray0 = (SparseArray)g0.get(v2);
                if(sparseArray0 == null) {
                    sparseArray0 = new SparseArray(4);
                    g0.put(v2, sparseArray0);
                    goto label_18;
                }
                typeface2 = (Typeface)sparseArray0.get(v1);
                if(typeface2 == null) {
                label_18:
                    w0.getClass();
                    long v3 = w.e(typeface0);
                    g g1 = v3 == 0L ? null : ((g)w0.a.get(v3));
                    if(g1 != null) {
                        Resources resources0 = context0.getResources();
                        h h0 = (h)w.c(g1.getEntries(), v, z, new u());  // 初始化器: Ljava/lang/Object;-><init>()V
                        if(h0 != null) {
                            typeface1 = n.createFromResourcesFontFile(context0, resources0, h0.getResourceId(), h0.getFileName(), 0, 0);
                            long v4 = w.e(typeface1);
                            if(v4 != 0L) {
                                w0.a.put(v4, g1);
                            }
                        }
                    }
                    int v5 = 1;
                    if(typeface1 == null) {
                        if(v < 600 && !z) {
                            v5 = 0;
                        }
                        else if(v < 600) {
                            v5 = 2;
                        }
                        else if(z) {
                            v5 = 3;
                        }
                        typeface1 = Typeface.create(typeface0, v5);
                    }
                    sparseArray0.put(v1, typeface1);
                    goto label_45;
                }
                goto label_47;
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
        label_45:
            __monitor_exit(object0);
            return typeface1;
        label_47:
            __monitor_exit(object0);
            return typeface2;
        }
        return null;
    }
}

