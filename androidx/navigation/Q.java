package androidx.navigation;

import androidx.lifecycle.D0;
import androidx.lifecycle.a;
import androidx.lifecycle.r0;
import androidx.savedstate.k;
import kotlin.jvm.internal.A;
import kotlin.reflect.d;
import n1.c;

public final class q extends a {
    public q(k k0) {
        A.checkNotNullParameter(k0, "owner");
        super(k0, null);
    }

    @Override  // androidx.lifecycle.a
    public final D0 create(String s, Class class0, r0 r00) {
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(class0, "modelClass");
        A.checkNotNullParameter(r00, "handle");
        return new r(r00);
    }

    @Override  // androidx.lifecycle.a
    public D0 create(d d0, c c0) {
        return super.create(d0, c0);
    }
}

