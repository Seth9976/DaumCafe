package ne;

import android.os.Build;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.Collection;

public final class b {
    public b() {
        super();
    }

    public static Object castToSuppLibClass(Class class0, InvocationHandler invocationHandler0) {
        return invocationHandler0 == null ? null : class0.cast(Proxy.newProxyInstance(b.class.getClassLoader(), new Class[]{class0}, invocationHandler0));
    }

    // 去混淆评级： 低(40)
    public static boolean containsFeature(Collection collection0, String s) {
        return collection0.contains(s) || ("eng".equals(Build.TYPE) || "userdebug".equals(Build.TYPE)) && collection0.contains(s + ":dev");
    }

    public static boolean containsFeature(String[] arr_s, String s) {
        return b.containsFeature(Arrays.asList(arr_s), s);
    }

    public static InvocationHandler createInvocationHandlerFor(Object object0) {
        return object0 == null ? null : new a(object0);
    }

    public static InvocationHandler[] createInvocationHandlersForArray(Object[] arr_object) {
        if(arr_object == null) {
            return null;
        }
        InvocationHandler[] arr_invocationHandler = new InvocationHandler[arr_object.length];
        for(int v = 0; v < arr_object.length; ++v) {
            arr_invocationHandler[v] = b.createInvocationHandlerFor(arr_object[v]);
        }
        return arr_invocationHandler;
    }

    public static Method dupeMethod(Method method0, ClassLoader classLoader0) {
        Class class0 = Class.forName(method0.getDeclaringClass().getName(), true, classLoader0);
        Class[] arr_class = method0.getParameterTypes();
        return class0.getDeclaredMethod(method0.getName(), arr_class);
    }

    public static Object getDelegateFromInvocationHandler(InvocationHandler invocationHandler0) {
        return invocationHandler0 == null ? null : ((a)invocationHandler0).getDelegate();
    }

    public static boolean instanceOfInOwnClassLoader(Object object0, String s) {
        try {
            return Class.forName(s, false, object0.getClass().getClassLoader()).isInstance(object0);
        }
        catch(ClassNotFoundException unused_ex) {
            return false;
        }
    }
}

