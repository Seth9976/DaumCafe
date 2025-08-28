package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import java.util.Collection;
import java.util.List;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import kotlin.reflect.jvm.internal.impl.types.x0;

public final class c implements b {
    public final E0 a;
    public NewCapturedTypeConstructor b;

    public c(E0 e00) {
        A.checkNotNullParameter(e00, "projection");
        super();
        this.a = e00;
        this.getProjection().getProjectionKind();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.calls.inference.b
    public n getBuiltIns() {
        n n0 = this.getProjection().getType().getConstructor().getBuiltIns();
        A.checkNotNullExpressionValue(n0, "projection.type.constructor.builtIns");
        return n0;
    }

    public Void getDeclarationDescriptor() [...] // Inlined contents

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.calls.inference.b
    public h getDeclarationDescriptor() {
        return null;
    }

    public final NewCapturedTypeConstructor getNewTypeConstructor() {
        return this.b;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.calls.inference.b
    public List getParameters() {
        return h0.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.calls.inference.b
    public E0 getProjection() {
        return this.a;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.calls.inference.b
    public Collection getSupertypes() {
        L l0 = this.getProjection().getProjectionKind() == Variance.OUT_VARIANCE ? this.getProjection().getType() : this.getBuiltIns().getNullableAnyType();
        A.checkNotNullExpressionValue(l0, "if (projection.projectio… builtIns.nullableAnyType");
        return f0.listOf(l0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.calls.inference.b
    public boolean isDenotable() {
        return false;
    }

    public c refine(k k0) {
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        E0 e00 = this.getProjection().refine(k0);
        A.checkNotNullExpressionValue(e00, "projection.refine(kotlinTypeRefiner)");
        return new c(e00);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.calls.inference.b
    public x0 refine(k k0) {
        return this.refine(k0);
    }

    public final void setNewTypeConstructor(NewCapturedTypeConstructor newCapturedTypeConstructor0) {
        this.b = newCapturedTypeConstructor0;
    }

    @Override
    public String toString() {
        return "CapturedTypeConstructor(" + this.getProjection() + ')';
    }
}

