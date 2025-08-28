package kotlin.reflect.jvm.internal;

import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.l;

public final class x extends e {
    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.t
    public Object visitConstructorDescriptor(l l0, Object object0) {
        return this.visitConstructorDescriptor(l0, ((L)object0));
    }

    public KCallableImpl visitConstructorDescriptor(l l0, L l1) {
        A.checkNotNullParameter(l0, "descriptor");
        A.checkNotNullParameter(l1, "data");
        throw new IllegalStateException("No constructors should appear here: " + l0);
    }
}

