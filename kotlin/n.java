package kotlin;

import U7.a;
import kotlin.jvm.internal.A;

public class n {
    public n() {
        super();
    }

    public static l lazy(a a0) [...] // Inlined contents

    public static final l lazy(Object object0, a a0) {
        A.checkNotNullParameter(a0, "initializer");
        return new SynchronizedLazyImpl(a0, object0);
    }

    public static l lazy(LazyThreadSafetyMode lazyThreadSafetyMode0, a a0) [...] // Inlined contents
}

