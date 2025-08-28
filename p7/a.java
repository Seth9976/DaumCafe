package P7;

import java.lang.reflect.Method;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;

public final class a {
    public static final a INSTANCE;
    public static final Method addSuppressed;
    public static final Method getSuppressed;

    static {
        Method method1;
        Method method0;
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        Class class0 = Throwable.class;
        Method[] arr_method = class0.getMethods();
        A.checkNotNull(arr_method);
        for(int v1 = 0; true; ++v1) {
            method0 = null;
            method1 = null;
            if(v1 >= arr_method.length) {
                break;
            }
            method0 = arr_method[v1];
            if(A.areEqual(method0.getName(), "addSuppressed")) {
                Class[] arr_class = method0.getParameterTypes();
                A.checkNotNullExpressionValue(arr_class, "getParameterTypes(...)");
                if(!A.areEqual(b0.singleOrNull(arr_class), class0)) {
                    continue;
                }
                break;
            }
        }
        a.addSuppressed = method0;
        for(int v = 0; v < arr_method.length; ++v) {
            Method method2 = arr_method[v];
            if(A.areEqual(method2.getName(), "getSuppressed")) {
                method1 = method2;
                break;
            }
        }
        a.getSuppressed = method1;
    }
}

