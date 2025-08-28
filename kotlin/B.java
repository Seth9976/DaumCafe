package kotlin;

import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;

public abstract class b {
    public static final Object a;

    static {
        b.a = a.getCOROUTINE_SUSPENDED();
    }

    public static final Object invoke(kotlin.a a0, Object object0) {
        A.checkNotNullParameter(a0, "<this>");
        return new e(a0.getBlock$kotlin_stdlib(), object0).runCallLoop();
    }
}

