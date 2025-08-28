package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;

public final class f {
    public static final f INSTANCE;
    public static e a;

    static {
        f.INSTANCE = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final e buildCache(Member member0) {
        A.checkNotNullParameter(member0, "member");
        Class class0 = member0.getClass();
        try {
            return new e(class0.getMethod("getParameters", null), ReflectClassUtilKt.getSafeClassLoader(class0).loadClass("java.lang.reflect.Parameter").getMethod("getName", null));
        }
        catch(NoSuchMethodException unused_ex) {
            return new e(null, null);
        }
    }

    public final List loadParameterNames(Member member0) {
        A.checkNotNullParameter(member0, "member");
        e e0 = f.a;
        if(e0 == null) {
            __monitor_enter(this);
            try {
                e0 = f.a;
                if(e0 == null) {
                    e0 = f.INSTANCE.buildCache(member0);
                    f.a = e0;
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
            __monitor_exit(this);
        }
        Method method0 = e0.getGetParameters();
        if(method0 == null) {
            return null;
        }
        Method method1 = e0.getGetName();
        if(method1 == null) {
            return null;
        }
        Object object0 = method0.invoke(member0, null);
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Array<*>");
        List list0 = new ArrayList(((Object[])object0).length);
        for(int v = 0; v < ((Object[])object0).length; ++v) {
            Object object1 = method1.invoke(((Object[])object0)[v], null);
            A.checkNotNull(object1, "null cannot be cast to non-null type kotlin.String");
            list0.add(((String)object1));
        }
        return list0;
    }
}

