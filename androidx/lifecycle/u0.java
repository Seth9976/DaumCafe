package androidx.lifecycle;

import kotlin.jvm.internal.A;
import kotlin.reflect.d;
import n1.c;

public final class u0 implements J0 {
    @Override  // androidx.lifecycle.J0
    public D0 create(Class class0) {
        return J0.super.create(class0);
    }

    @Override  // androidx.lifecycle.J0
    public D0 create(Class class0, c c0) {
        A.checkNotNullParameter(class0, "modelClass");
        A.checkNotNullParameter(c0, "extras");
        return new w0();
    }

    @Override  // androidx.lifecycle.J0
    public D0 create(d d0, c c0) {
        return J0.super.create(d0, c0);
    }
}

