package kotlinx.coroutines;

import U7.p;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.j;
import kotlin.coroutines.k;
import kotlin.coroutines.l;
import kotlin.coroutines.m;
import kotlin.f;

public abstract class L0 {
    @f
    public static void cancel(N0 n00) {
        n00.cancel(null);
    }

    public static void cancel$default(N0 n00, CancellationException cancellationException0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
        }
        if((v & 1) != 0) {
            cancellationException0 = null;
        }
        n00.cancel(cancellationException0);
    }

    public static boolean cancel$default(N0 n00, Throwable throwable0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
        }
        if((v & 1) != 0) {
            throwable0 = null;
        }
        return n00.cancel(throwable0);
    }

    public static Object fold(N0 n00, Object object0, p p0) {
        return j.fold(n00, object0, p0);
    }

    public static k get(N0 n00, l l0) {
        return j.get(n00, l0);
    }

    public static void getParent$annotations() {
    }

    public static l0 invokeOnCompletion$default(N0 n00, boolean z, boolean z1, U7.l l0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
        }
        if((v & 1) != 0) {
            z = false;
        }
        if((v & 2) != 0) {
            z1 = true;
        }
        return n00.invokeOnCompletion(z, z1, l0);
    }

    public static m minusKey(N0 n00, l l0) {
        return j.minusKey(n00, l0);
    }

    public static m plus(N0 n00, m m0) {
        return j.plus(n00, m0);
    }

    @f
    public static N0 plus(N0 n00, N0 n01) [...] // Inlined contents
}

