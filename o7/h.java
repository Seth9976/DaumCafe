package O7;

import java.lang.reflect.Method;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.internal.A;

public final class h {
    public static final h INSTANCE;
    public static final g a;
    public static g b;

    static {
        h.INSTANCE = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
        h.a = new g(null, null, null);
    }

    public final String getModuleName(BaseContinuationImpl baseContinuationImpl0) {
        A.checkNotNullParameter(baseContinuationImpl0, "continuation");
        g g0 = h.b;
        g g1 = h.a;
        if(g0 == null) {
            try {
                g g2 = new g(Class.class.getDeclaredMethod("getModule", null), baseContinuationImpl0.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), baseContinuationImpl0.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                h.b = g2;
                g0 = g2;
            }
            catch(Exception unused_ex) {
                h.b = g1;
                g0 = g1;
            }
        }
        if(g0 == g1) {
            return null;
        }
        Method method0 = g0.getModuleMethod;
        if(method0 != null) {
            Object object0 = method0.invoke(baseContinuationImpl0.getClass(), null);
            if(object0 != null) {
                Method method1 = g0.getDescriptorMethod;
                if(method1 != null) {
                    Object object1 = method1.invoke(object0, null);
                    if(object1 != null) {
                        Object object2 = g0.nameMethod == null ? null : g0.nameMethod.invoke(object1, null);
                        return object2 instanceof String ? ((String)object2) : null;
                    }
                }
            }
        }
        return null;
    }
}

