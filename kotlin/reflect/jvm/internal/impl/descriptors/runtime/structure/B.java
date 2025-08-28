package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Method;
import kotlin.jvm.internal.A;

public final class b {
    public static final b INSTANCE;
    public static a a;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static a a(Object object0) {
        a a0 = b.a;
        if(a0 == null) {
            Class class0 = object0.getClass();
            try {
                a0 = new a(class0.getMethod("getType", null), class0.getMethod("getAccessor", null));
            }
            catch(NoSuchMethodException unused_ex) {
                a0 = new a(null, null);
            }
            b.a = a0;
        }
        return a0;
    }

    public final Method loadGetAccessor(Object object0) {
        A.checkNotNullParameter(object0, "recordComponent");
        Method method0 = b.a(object0).getGetAccessor();
        if(method0 == null) {
            return null;
        }
        Object object1 = method0.invoke(object0, null);
        A.checkNotNull(object1, "null cannot be cast to non-null type java.lang.reflect.Method");
        return (Method)object1;
    }

    public final Class loadGetType(Object object0) {
        A.checkNotNullParameter(object0, "recordComponent");
        Method method0 = b.a(object0).getGetType();
        if(method0 == null) {
            return null;
        }
        Object object1 = method0.invoke(object0, null);
        A.checkNotNull(object1, "null cannot be cast to non-null type java.lang.Class<*>");
        return (Class)object1;
    }
}

