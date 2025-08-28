package kotlin.coroutines;

import U7.l;
import U7.p;
import kotlin.L;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;

public abstract class h {
    public static final d createCoroutine(l l0, d d0) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(d0, "completion");
        return new o(IntrinsicsKt__IntrinsicsJvmKt.intercepted(IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted(l0, d0)), a.getCOROUTINE_SUSPENDED());
    }

    public static final d createCoroutine(p p0, Object object0, d d0) {
        A.checkNotNullParameter(p0, "<this>");
        A.checkNotNullParameter(d0, "completion");
        return new o(IntrinsicsKt__IntrinsicsJvmKt.intercepted(IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted(p0, object0, d0)), a.getCOROUTINE_SUSPENDED());
    }

    public static void getCoroutineContext$annotations() {
    }

    public static final void startCoroutine(l l0, d d0) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(d0, "completion");
        IntrinsicsKt__IntrinsicsJvmKt.intercepted(IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted(l0, d0)).resumeWith(L.INSTANCE);
    }

    public static final void startCoroutine(p p0, Object object0, d d0) {
        A.checkNotNullParameter(p0, "<this>");
        A.checkNotNullParameter(d0, "completion");
        IntrinsicsKt__IntrinsicsJvmKt.intercepted(IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted(p0, object0, d0)).resumeWith(L.INSTANCE);
    }
}

