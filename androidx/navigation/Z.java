package androidx.navigation;

import androidx.lifecycle.D0;
import androidx.lifecycle.J0;
import kotlin.jvm.internal.A;
import kotlin.reflect.d;
import n1.c;

public final class z implements J0 {
    @Override  // androidx.lifecycle.J0
    public D0 create(Class class0) {
        A.checkNotNullParameter(class0, "modelClass");
        return new B();
    }

    @Override  // androidx.lifecycle.J0
    public D0 create(Class class0, c c0) {
        return J0.super.create(class0, c0);
    }

    @Override  // androidx.lifecycle.J0
    public D0 create(d d0, c c0) {
        return J0.super.create(d0, c0);
    }
}

