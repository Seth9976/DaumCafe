package androidx.lifecycle.compose;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.Z0;
import androidx.lifecycle.F;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import kotlin.Result;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.r;

public abstract class p {
    public static final Z0 a;

    static {
        Object object2;
        Z0 z00;
        Object object0 = null;
        try {
            ClassLoader classLoader0 = F.class.getClassLoader();
            A.checkNotNull(classLoader0);
            Method method0 = classLoader0.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalLifecycleOwner", null);
            Annotation[] arr_annotation = method0.getAnnotations();
            int v = 0;
            while(v < arr_annotation.length) {
                if(!(arr_annotation[v] instanceof f)) {
                    ++v;
                    continue;
                }
                z00 = null;
                goto label_14;
            }
            Object object1 = method0.invoke(null, null);
            z00 = object1 instanceof Z0 ? ((Z0)object1) : null;
        label_14:
            object2 = z00;
        }
        catch(Throwable throwable0) {
            object2 = Result.constructor-impl(r.createFailure(throwable0));
        }
        if(!Result.isFailure-impl(object2)) {
            object0 = object2;
        }
        Z0 z01 = (Z0)object0;
        if(z01 == null) {
            z01 = CompositionLocalKt.staticCompositionLocalOf(LocalLifecycleOwnerKt.LocalLifecycleOwner.1.1.INSTANCE);
        }
        p.a = z01;
    }

    public static final Z0 getLocalLifecycleOwner() {
        return p.a;
    }

    public static void getLocalLifecycleOwner$annotations() {
    }
}

