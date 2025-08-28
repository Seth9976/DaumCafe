package kotlin;

import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public abstract class c {
    public c(s s0) {
        super();
    }

    public abstract Object callRecursive(Object arg1, d arg2);

    public abstract Object callRecursive(a arg1, Object arg2, d arg3);

    @f
    public final Void invoke(a a0, Object object0) {
        A.checkNotNullParameter(a0, "<this>");
        throw new UnsupportedOperationException("Should not be called from DeepRecursiveScope");
    }
}

