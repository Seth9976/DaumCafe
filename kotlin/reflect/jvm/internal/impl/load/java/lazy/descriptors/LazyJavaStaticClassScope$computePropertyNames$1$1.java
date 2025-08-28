package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import U7.l;
import java.util.Collection;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;

final class LazyJavaStaticClassScope.computePropertyNames.1.1 extends Lambda implements l {
    public static final LazyJavaStaticClassScope.computePropertyNames.1.1 INSTANCE;

    static {
        LazyJavaStaticClassScope.computePropertyNames.1.1.INSTANCE = new LazyJavaStaticClassScope.computePropertyNames.1.1();
    }

    public LazyJavaStaticClassScope.computePropertyNames.1.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((o)object0));
    }

    public final Collection invoke(o o0) {
        A.checkNotNullParameter(o0, "it");
        return o0.getVariableNames();
    }
}

