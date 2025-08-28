package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Method;
import kotlin.jvm.internal.A;

public final class d {
    public static final d INSTANCE;
    public static c a;

    static {
        d.INSTANCE = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static c a() {
        c c0 = d.a;
        if(c0 == null) {
            try {
                c0 = new c(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null));
            }
            catch(NoSuchMethodException unused_ex) {
                c0 = new c(null, null, null, null);
            }
            d.a = c0;
        }
        return c0;
    }

    public final Class[] loadGetPermittedSubclasses(Class class0) {
        A.checkNotNullParameter(class0, "clazz");
        Method method0 = d.a().getGetPermittedSubclasses();
        if(method0 == null) {
            return null;
        }
        Object object0 = method0.invoke(class0, null);
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
        return (Class[])object0;
    }

    public final Object[] loadGetRecordComponents(Class class0) {
        A.checkNotNullParameter(class0, "clazz");
        Method method0 = d.a().getGetRecordComponents();
        return method0 == null ? null : ((Object[])method0.invoke(class0, null));
    }

    public final Boolean loadIsRecord(Class class0) {
        A.checkNotNullParameter(class0, "clazz");
        Method method0 = d.a().isRecord();
        if(method0 == null) {
            return null;
        }
        Object object0 = method0.invoke(class0, null);
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean)object0;
    }

    public final Boolean loadIsSealed(Class class0) {
        A.checkNotNullParameter(class0, "clazz");
        Method method0 = d.a().isSealed();
        if(method0 == null) {
            return null;
        }
        Object object0 = method0.invoke(class0, null);
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean)object0;
    }
}

