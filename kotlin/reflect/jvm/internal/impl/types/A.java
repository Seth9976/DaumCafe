package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.types.checker.k;

public final class a extends u {
    public final T c;
    public final T d;

    public a(T t0, T t1) {
        A.checkNotNullParameter(t0, "delegate");
        A.checkNotNullParameter(t1, "abbreviation");
        super();
        this.c = t0;
        this.d = t1;
    }

    public final T getAbbreviation() {
        return this.d;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.u
    public final T getDelegate() {
        return this.c;
    }

    public final T getExpandedType() {
        return this.c;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.T
    public T makeNullableAsSpecified(boolean z) {
        return this.makeNullableAsSpecified(z);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 makeNullableAsSpecified(boolean z) {
        return this.makeNullableAsSpecified(z);
    }

    public a makeNullableAsSpecified(boolean z) {
        return new a(this.c.makeNullableAsSpecified(z), this.d.makeNullableAsSpecified(z));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.u
    public L refine(k k0) {
        return this.refine(k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.u
    public T refine(k k0) {
        return this.refine(k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.u
    public U0 refine(k k0) {
        return this.refine(k0);
    }

    public a refine(k k0) {
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        L l0 = k0.refineType(this.c);
        A.checkNotNull(l0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        L l1 = k0.refineType(this.d);
        A.checkNotNull(l1, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new a(((T)l0), ((T)l1));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.T
    public T replaceAttributes(m0 m00) {
        A.checkNotNullParameter(m00, "newAttributes");
        return new a(this.c.replaceAttributes(m00), this.d);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 replaceAttributes(m0 m00) {
        return this.replaceAttributes(m00);
    }

    public a replaceDelegate(T t0) {
        A.checkNotNullParameter(t0, "delegate");
        return new a(t0, this.d);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.u
    public u replaceDelegate(T t0) {
        return this.replaceDelegate(t0);
    }
}

