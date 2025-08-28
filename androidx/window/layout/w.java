package androidx.window.layout;

import U7.a;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.d;

public final class w {
    public static final w INSTANCE;
    public static final l a;

    static {
        w.INSTANCE = new w();  // 初始化器: Ljava/lang/Object;-><init>()V
        w.a = n.lazy(SafeWindowLayoutComponentProvider.windowLayoutComponent.2.INSTANCE);
    }

    public static boolean a(a a0) {
        try {
            return ((Boolean)a0.invoke()).booleanValue();
        }
        catch(ClassNotFoundException | NoSuchMethodException unused_ex) {
            return false;
        }
    }

    // 去混淆评级： 低(20)
    public static final boolean access$canUseWindowLayoutComponent(w w0, ClassLoader classLoader0) {
        w0.getClass();
        return w.a(new SafeWindowLayoutComponentProvider.isWindowLayoutProviderValid.1(classLoader0)) && w.a(new SafeWindowLayoutComponentProvider.isWindowExtensionsValid.1(classLoader0)) && w.a(new SafeWindowLayoutComponentProvider.isWindowLayoutComponentValid.1(classLoader0)) && w.a(new SafeWindowLayoutComponentProvider.isFoldingFeatureValid.1(classLoader0));
    }

    public static final boolean access$doesReturn(w w0, Method method0, Class class0) {
        w0.getClass();
        return method0.getReturnType().equals(class0);
    }

    public static final boolean access$doesReturn(w w0, Method method0, d d0) {
        w0.getClass();
        Class class0 = T7.a.getJavaClass(d0);
        return method0.getReturnType().equals(class0);
    }

    public static final Class access$foldingFeatureClass(w w0, ClassLoader classLoader0) {
        w0.getClass();
        return classLoader0.loadClass("androidx.window.extensions.layout.FoldingFeature");
    }

    public static final boolean access$isPublic(w w0, Method method0) {
        w0.getClass();
        return Modifier.isPublic(method0.getModifiers());
    }

    public static final Class access$windowExtensionsClass(w w0, ClassLoader classLoader0) {
        w0.getClass();
        return classLoader0.loadClass("androidx.window.extensions.WindowExtensions");
    }

    public static final Class access$windowExtensionsProviderClass(w w0, ClassLoader classLoader0) {
        w0.getClass();
        return classLoader0.loadClass("androidx.window.extensions.WindowExtensionsProvider");
    }

    public static final Class access$windowLayoutComponentClass(w w0, ClassLoader classLoader0) {
        w0.getClass();
        return classLoader0.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
    }

    public final WindowLayoutComponent getWindowLayoutComponent() {
        return (WindowLayoutComponent)w.a.getValue();
    }
}

