package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.renderer.i;
import kotlin.reflect.jvm.internal.impl.renderer.o;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import x8.d;

public final class z extends E implements d {
    public final m0 e;

    public z(n n0, m0 m00) {
        A.checkNotNullParameter(n0, "builtIns");
        A.checkNotNullParameter(m00, "attributes");
        T t0 = n0.getNothingType();
        A.checkNotNullExpressionValue(t0, "builtIns.nothingType");
        T t1 = n0.getNullableAnyType();
        A.checkNotNullExpressionValue(t1, "builtIns.nullableAnyType");
        super(t0, t1);
        this.e = m00;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.E
    public m0 getAttributes() {
        return this.e;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.E
    public T getDelegate() {
        return this.getUpperBound();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.E
    public boolean isMarkedNullable() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 makeNullableAsSpecified(boolean z) {
        return this;
    }

    public z makeNullableAsSpecified(boolean z) [...] // Inlined contents

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public L refine(k k0) {
        return this.refine(k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 refine(k k0) {
        return this.refine(k0);
    }

    public z refine(k k0) {
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.E
    public String render(i i0, o o0) {
        A.checkNotNullParameter(i0, "renderer");
        A.checkNotNullParameter(o0, "options");
        return "dynamic";
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 replaceAttributes(m0 m00) {
        return this.replaceAttributes(m00);
    }

    public z replaceAttributes(m0 m00) {
        A.checkNotNullParameter(m00, "newAttributes");
        return new z(TypeUtilsKt.getBuiltIns(this.getDelegate()), m00);
    }
}

