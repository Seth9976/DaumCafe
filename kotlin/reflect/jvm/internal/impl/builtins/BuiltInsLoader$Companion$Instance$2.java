package kotlin.reflect.jvm.internal.impl.builtins;

import U7.a;
import java.util.ServiceLoader;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

final class BuiltInsLoader.Companion.Instance.2 extends Lambda implements a {
    public static final BuiltInsLoader.Companion.Instance.2 INSTANCE;

    static {
        BuiltInsLoader.Companion.Instance.2.INSTANCE = new BuiltInsLoader.Companion.Instance.2();
    }

    public BuiltInsLoader.Companion.Instance.2() {
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final b invoke() {
        ServiceLoader serviceLoader0 = ServiceLoader.load(b.class, b.class.getClassLoader());
        A.checkNotNullExpressionValue(serviceLoader0, "implementations");
        b b0 = (b)s0.firstOrNull(serviceLoader0);
        if(b0 == null) {
            throw new IllegalStateException("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
        }
        return b0;
    }
}

