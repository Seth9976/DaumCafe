package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;

final class LazyJavaScope.retainMostSpecificMethods.mostSpecificMethods.1 extends Lambda implements l {
    public static final LazyJavaScope.retainMostSpecificMethods.mostSpecificMethods.1 INSTANCE;

    static {
        LazyJavaScope.retainMostSpecificMethods.mostSpecificMethods.1.INSTANCE = new LazyJavaScope.retainMostSpecificMethods.mostSpecificMethods.1();
    }

    public LazyJavaScope.retainMostSpecificMethods.mostSpecificMethods.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((m0)object0));
    }

    public final b invoke(m0 m00) {
        A.checkNotNullParameter(m00, "$this$selectMostSpecificInEachOverridableGroup");
        return m00;
    }
}

