package androidx.window.layout;

import U7.a;
import android.graphics.Rect;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 6, 0}, xi = 0x30)
final class SafeWindowLayoutComponentProvider.isFoldingFeatureValid.1 extends Lambda implements a {
    final ClassLoader $classLoader;

    public SafeWindowLayoutComponentProvider.isFoldingFeatureValid.1(ClassLoader classLoader0) {
        this.$classLoader = classLoader0;
        super(0);
    }

    public final Boolean invoke() {
        w w0 = w.INSTANCE;
        Class class0 = w.access$foldingFeatureClass(w0, this.$classLoader);
        Method method0 = class0.getMethod("getBounds", null);
        Method method1 = class0.getMethod("getType", null);
        Method method2 = class0.getMethod("getState", null);
        A.checkNotNullExpressionValue(method0, "getBoundsMethod");
        if(w.access$doesReturn(w0, method0, G.getOrCreateKotlinClass(Rect.class)) && w.access$isPublic(w0, method0)) {
            A.checkNotNullExpressionValue(method1, "getTypeMethod");
            Class class1 = Integer.TYPE;
            if(w.access$doesReturn(w0, method1, G.getOrCreateKotlinClass(class1)) && w.access$isPublic(w0, method1)) {
                A.checkNotNullExpressionValue(method2, "getStateMethod");
                return !w.access$doesReturn(w0, method2, G.getOrCreateKotlinClass(class1)) || !w.access$isPublic(w0, method2) ? false : true;
            }
        }
        return false;
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

