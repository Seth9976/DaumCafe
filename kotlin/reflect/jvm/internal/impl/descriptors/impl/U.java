package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.n;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;

public final class u extends Q {
    public u(U u0, d d0) {
        A.checkNotNullParameter(u0, "module");
        A.checkNotNullParameter(d0, "fqName");
        super(u0, d0);
    }

    public n getMemberScope() {
        return n.INSTANCE;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.Q
    public o getMemberScope() {
        return this.getMemberScope();
    }
}

