package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import U7.a;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.types.R0;
import kotlin.reflect.jvm.internal.impl.types.T;

public final class b implements a {
    public final e b;

    public b(e e0) {
        super();
        this.b = e0;
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public T invoke() {
        o o0 = this.b.getUnsubstitutedMemberScope();
        kotlin.reflect.jvm.internal.impl.descriptors.impl.a a0 = new kotlin.reflect.jvm.internal.impl.descriptors.impl.a(this);
        return R0.makeUnsubstitutedType(this.b, o0, a0);
    }
}

