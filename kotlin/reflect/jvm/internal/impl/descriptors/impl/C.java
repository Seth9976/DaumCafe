package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import U7.a;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.k;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;

public final class c implements a {
    public final e b;

    public c(e e0) {
        super();
        this.b = e0;
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public o invoke() {
        return new k(this.b.getUnsubstitutedMemberScope());
    }
}

