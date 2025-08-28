package kotlin.coroutines;

import U7.p;
import kotlin.jvm.internal.A;

public abstract class e {
    public static Object fold(g g0, Object object0, p p0) {
        A.checkNotNullParameter(p0, "operation");
        return j.fold(g0, object0, p0);
    }

    public static k get(g g0, l l0) {
        A.checkNotNullParameter(l0, "key");
        if(l0 instanceof b) {
            if(((b)l0).isSubKey$kotlin_stdlib(((a)g0).getKey())) {
                k k0 = ((b)l0).tryCast$kotlin_stdlib(g0);
                return k0 == null ? null : k0;
            }
            return null;
        }
        if(g.Key == l0) {
            A.checkNotNull(g0, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
            return g0;
        }
        return null;
    }

    public static m minusKey(g g0, l l0) {
        A.checkNotNullParameter(l0, "key");
        if(l0 instanceof b) {
            return ((b)l0).isSubKey$kotlin_stdlib(((a)g0).getKey()) && ((b)l0).tryCast$kotlin_stdlib(g0) != null ? EmptyCoroutineContext.INSTANCE : g0;
        }
        return g.Key == l0 ? EmptyCoroutineContext.INSTANCE : g0;
    }

    public static m plus(g g0, m m0) {
        A.checkNotNullParameter(m0, "context");
        return j.plus(g0, m0);
    }

    public static void releaseInterceptedContinuation(g g0, d d0) {
        A.checkNotNullParameter(d0, "continuation");
    }
}

