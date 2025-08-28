package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import x8.c;

public final class s extends u implements p, c {
    public static final r Companion;
    public final T c;
    public final boolean d;

    static {
        s.Companion = new r(null);
    }

    public s(T t0, boolean z) {
        super();
        this.c = t0;
        this.d = z;
    }

    public s(T t0, boolean z, kotlin.jvm.internal.s s0) {
        this(t0, z);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.u
    public final T getDelegate() {
        return this.c;
    }

    public final T getOriginal() {
        return this.c;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.u
    public boolean isMarkedNullable() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.p
    public boolean isTypeParameter() {
        this.c.getConstructor();
        return this.c.getConstructor().getDeclarationDescriptor() instanceof v0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.T
    public T makeNullableAsSpecified(boolean z) {
        return z ? this.c.makeNullableAsSpecified(true) : this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 makeNullableAsSpecified(boolean z) {
        return this.makeNullableAsSpecified(z);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.T
    public T replaceAttributes(m0 m00) {
        A.checkNotNullParameter(m00, "newAttributes");
        return new s(this.c.replaceAttributes(m00), this.d);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 replaceAttributes(m0 m00) {
        return this.replaceAttributes(m00);
    }

    public s replaceDelegate(T t0) {
        A.checkNotNullParameter(t0, "delegate");
        return new s(t0, this.d);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.u
    public u replaceDelegate(T t0) {
        return this.replaceDelegate(t0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.p
    public L substitutionResult(L l0) {
        A.checkNotNullParameter(l0, "replacement");
        return X.makeDefinitelyNotNullOrNotNull(l0.unwrap(), this.d);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.T
    public String toString() {
        return this.c + " & Any";
    }
}

