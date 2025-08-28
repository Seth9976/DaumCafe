package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import kotlin.reflect.jvm.internal.impl.types.checker.r;

public abstract class f extends T {
    public static final e Companion;
    public final boolean c;

    static {
        f.Companion = new e(null);
    }

    public f(r r0, boolean z) {
        A.checkNotNullParameter(r0, "originalTypeVariable");
        super();
        this.c = z;
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public List getArguments() {
        return h0.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public m0 getAttributes() {
        return m0.Companion.getEmpty();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public o getMemberScope() {
        return null;
    }

    public final r getOriginalTypeVariable() [...] // Inlined contents

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public boolean isMarkedNullable() {
        return this.c;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.T
    public T makeNullableAsSpecified(boolean z) {
        return z == this.isMarkedNullable() ? this : this.materialize(z);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 makeNullableAsSpecified(boolean z) {
        return this.makeNullableAsSpecified(z);
    }

    public abstract f materialize(boolean arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public L refine(k k0) {
        return this.refine(k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 refine(k k0) {
        return this.refine(k0);
    }

    public f refine(k k0) {
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.T
    public T replaceAttributes(m0 m00) {
        A.checkNotNullParameter(m00, "newAttributes");
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 replaceAttributes(m0 m00) {
        return this.replaceAttributes(m00);
    }
}

