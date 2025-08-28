package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import U7.a;
import java.util.Collections;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.LazyScopeAdapter;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.m0;

public final class k implements a {
    public final i b;
    public final m c;

    public k(m m0, i i0) {
        super();
        this.c = m0;
        this.b = i0;
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public T invoke() {
        return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(m0.Companion.getEmpty(), this.c.getTypeConstructor(), Collections.emptyList(), false, new LazyScopeAdapter(new j(this)));
    }
}

