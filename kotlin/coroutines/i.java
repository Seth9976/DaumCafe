package kotlin.coroutines;

import Ca.b;
import kotlin.jvm.internal.A;

public abstract class i {
    public static m plus(m m0, m m1) {
        A.checkNotNullParameter(m1, "context");
        return m1 == EmptyCoroutineContext.INSTANCE ? m0 : ((m)m1.fold(m0, new b(20)));
    }
}

