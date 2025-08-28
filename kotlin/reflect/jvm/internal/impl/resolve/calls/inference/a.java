package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.U0;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.m0;
import kotlin.reflect.jvm.internal.impl.types.x0;
import v8.i;
import x8.b;

public final class a extends T implements b {
    public final E0 c;
    public final kotlin.reflect.jvm.internal.impl.resolve.calls.inference.b d;
    public final boolean e;
    public final m0 f;

    public a(E0 e00, kotlin.reflect.jvm.internal.impl.resolve.calls.inference.b b0, boolean z, m0 m00) {
        A.checkNotNullParameter(e00, "typeProjection");
        A.checkNotNullParameter(b0, "constructor");
        A.checkNotNullParameter(m00, "attributes");
        super();
        this.c = e00;
        this.d = b0;
        this.e = z;
        this.f = m00;
    }

    public a(E0 e00, kotlin.reflect.jvm.internal.impl.resolve.calls.inference.b b0, boolean z, m0 m00, int v, s s0) {
        if((v & 2) != 0) {
            b0 = new c(e00);
        }
        if((v & 4) != 0) {
            z = false;
        }
        if((v & 8) != 0) {
            m00 = m0.Companion.getEmpty();
        }
        this(e00, b0, z, m00);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public List getArguments() {
        return h0.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public m0 getAttributes() {
        return this.f;
    }

    public kotlin.reflect.jvm.internal.impl.resolve.calls.inference.b getConstructor() {
        return this.d;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public x0 getConstructor() {
        return this.getConstructor();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public o getMemberScope() {
        return i.createErrorScope(ErrorScopeKind.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public boolean isMarkedNullable() {
        return this.e;
    }

    public a makeNullableAsSpecified(boolean z) {
        return z == this.isMarkedNullable() ? this : new a(this.c, this.getConstructor(), z, this.getAttributes());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.T
    public T makeNullableAsSpecified(boolean z) {
        return this.makeNullableAsSpecified(z);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 makeNullableAsSpecified(boolean z) {
        return this.makeNullableAsSpecified(z);
    }

    public a refine(k k0) {
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        E0 e00 = this.c.refine(k0);
        A.checkNotNullExpressionValue(e00, "typeProjection.refine(kotlinTypeRefiner)");
        return new a(e00, this.getConstructor(), this.isMarkedNullable(), this.getAttributes());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public L refine(k k0) {
        return this.refine(k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 refine(k k0) {
        return this.refine(k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.T
    public T replaceAttributes(m0 m00) {
        A.checkNotNullParameter(m00, "newAttributes");
        return new a(this.c, this.getConstructor(), this.isMarkedNullable(), m00);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 replaceAttributes(m0 m00) {
        return this.replaceAttributes(m00);
    }

    // 去混淆评级： 低(20)
    @Override  // kotlin.reflect.jvm.internal.impl.types.T
    public String toString() {
        return "Captured(" + this.c + ')' + (this.isMarkedNullable() ? "?" : "");
    }
}

