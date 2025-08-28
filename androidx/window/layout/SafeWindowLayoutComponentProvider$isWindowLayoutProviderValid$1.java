package androidx.window.layout;

import U7.a;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 6, 0}, xi = 0x30)
final class SafeWindowLayoutComponentProvider.isWindowLayoutProviderValid.1 extends Lambda implements a {
    final ClassLoader $classLoader;

    public SafeWindowLayoutComponentProvider.isWindowLayoutProviderValid.1(ClassLoader classLoader0) {
        this.$classLoader = classLoader0;
        super(0);
    }

    public final Boolean invoke() {
        Method method0 = w.access$windowExtensionsProviderClass(w.INSTANCE, this.$classLoader).getDeclaredMethod("getWindowExtensions", null);
        Class class0 = w.access$windowExtensionsClass(w.INSTANCE, this.$classLoader);
        A.checkNotNullExpressionValue(method0, "getWindowExtensionsMethod");
        A.checkNotNullExpressionValue(class0, "windowExtensionsClass");
        return !w.access$doesReturn(w.INSTANCE, method0, class0) || !w.access$isPublic(w.INSTANCE, method0) ? false : true;
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

