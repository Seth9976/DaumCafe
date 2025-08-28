package kotlin.reflect.jvm.internal.impl.types;

import U7.l;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import v8.f;
import v8.j;

public final class U extends T {
    public final x0 c;
    public final List d;
    public final boolean e;
    public final o f;
    public final l g;

    public U(x0 x00, List list0, boolean z, o o0, l l0) {
        A.checkNotNullParameter(x00, "constructor");
        A.checkNotNullParameter(list0, "arguments");
        A.checkNotNullParameter(o0, "memberScope");
        A.checkNotNullParameter(l0, "refinedTypeFactory");
        super();
        this.c = x00;
        this.d = list0;
        this.e = z;
        this.f = o0;
        this.g = l0;
        if(this.getMemberScope() instanceof f && !(this.getMemberScope() instanceof j)) {
            throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + this.getMemberScope() + '\n' + this.getConstructor());
        }
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public List getArguments() {
        return this.d;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public m0 getAttributes() {
        return m0.Companion.getEmpty();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public x0 getConstructor() {
        return this.c;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public o getMemberScope() {
        return this.f;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public boolean isMarkedNullable() {
        return this.e;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.T
    public T makeNullableAsSpecified(boolean z) {
        if(z == this.isMarkedNullable()) {
            return this;
        }
        return z ? new Q(this) : new O(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 makeNullableAsSpecified(boolean z) {
        return this.makeNullableAsSpecified(z);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public L refine(k k0) {
        return this.refine(k0);
    }

    public T refine(k k0) {
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        T t0 = (T)this.g.invoke(k0);
        return t0 == null ? this : t0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 refine(k k0) {
        return this.refine(k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.T
    public T replaceAttributes(m0 m00) {
        A.checkNotNullParameter(m00, "newAttributes");
        return m00.isEmpty() ? this : new V(this, m00);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 replaceAttributes(m0 m00) {
        return this.replaceAttributes(m00);
    }
}

