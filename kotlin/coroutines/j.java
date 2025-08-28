package kotlin.coroutines;

import U7.p;
import kotlin.jvm.internal.A;

public abstract class j {
    public static Object fold(k k0, Object object0, p p0) {
        A.checkNotNullParameter(p0, "operation");
        return p0.invoke(object0, k0);
    }

    public static k get(k k0, l l0) {
        A.checkNotNullParameter(l0, "key");
        if(A.areEqual(k0.getKey(), l0)) {
            A.checkNotNull(k0, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
            return k0;
        }
        return null;
    }

    public static m minusKey(k k0, l l0) {
        A.checkNotNullParameter(l0, "key");
        return A.areEqual(k0.getKey(), l0) ? EmptyCoroutineContext.INSTANCE : k0;
    }

    public static m plus(k k0, m m0) {
        A.checkNotNullParameter(m0, "context");
        return i.plus(k0, m0);
    }
}

