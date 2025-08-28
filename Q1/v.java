package Q1;

import java.lang.reflect.InvocationHandler;

public abstract class V {
    public static InvocationHandler a() {
        return (InvocationHandler)Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, V.getWebViewClassLoader()).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    public static f0 getCompatConverter() {
        return T.a;
    }

    public static X getFactory() {
        return U.a;
    }

    public static ClassLoader getWebViewClassLoader() {
        return r.getWebViewClassLoader();
    }
}

