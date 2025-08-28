package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.f0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.types.B;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.G0;
import kotlin.reflect.jvm.internal.impl.types.I;
import kotlin.reflect.jvm.internal.impl.types.K0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.m0;
import kotlin.reflect.jvm.internal.impl.types.x0;
import kotlin.t;
import v8.i;

public final class h extends K0 {
    public static final g Companion;
    public final f a;
    public final TypeParameterUpperBoundEraser b;
    public static final a c;
    public static final a d;

    static {
        h.Companion = new g(null);
        h.c = b.toAttributes$default(TypeUsage.COMMON, false, true, null, 5, null).withFlexibility(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND);
        h.d = b.toAttributes$default(TypeUsage.COMMON, false, true, null, 5, null).withFlexibility(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND);
    }

    public h() {
        this(null, 1, null);
    }

    public h(TypeParameterUpperBoundEraser typeParameterUpperBoundEraser0) {
        super();
        f f0 = new f();
        this.a = f0;
        if(typeParameterUpperBoundEraser0 == null) {
            typeParameterUpperBoundEraser0 = new TypeParameterUpperBoundEraser(f0, null, 2, null);
        }
        this.b = typeParameterUpperBoundEraser0;
    }

    public h(TypeParameterUpperBoundEraser typeParameterUpperBoundEraser0, int v, s s0) {
        if((v & 1) != 0) {
            typeParameterUpperBoundEraser0 = null;
        }
        this(typeParameterUpperBoundEraser0);
    }

    public final Pair a(T t0, kotlin.reflect.jvm.internal.impl.descriptors.f f0, a a0) {
        if(t0.getConstructor().getParameters().isEmpty()) {
            return t.to(t0, Boolean.FALSE);
        }
        if(n.isArray(t0)) {
            E0 e00 = (E0)t0.getArguments().get(0);
            Variance variance0 = e00.getProjectionKind();
            L l0 = e00.getType();
            A.checkNotNullExpressionValue(l0, "componentTypeProjection.type");
            List list0 = f0.listOf(new G0(variance0, this.b(l0, a0)));
            return t.to(KotlinTypeFactory.simpleType$default(t0.getAttributes(), t0.getConstructor(), list0, t0.isMarkedNullable(), null, 16, null), Boolean.FALSE);
        }
        if(N.isError(t0)) {
            String[] arr_s = {t0.getConstructor().toString()};
            return t.to(i.createErrorType(ErrorTypeKind.ERROR_RAW_TYPE, arr_s), Boolean.FALSE);
        }
        o o0 = f0.getMemberScope(this);
        A.checkNotNullExpressionValue(o0, "declaration.getMemberScope(this)");
        m0 m00 = t0.getAttributes();
        x0 x00 = f0.getTypeConstructor();
        A.checkNotNullExpressionValue(x00, "declaration.typeConstructor");
        List list1 = f0.getTypeConstructor().getParameters();
        A.checkNotNullExpressionValue(list1, "declaration.typeConstructor.parameters");
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list1, 10));
        for(Object object0: list1) {
            A.checkNotNullExpressionValue(((v0)object0), "parameter");
            arrayList0.add(B.computeProjection$default(this.a, ((v0)object0), a0, this.b, null, 8, null));
        }
        return t.to(KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(m00, x00, arrayList0, t0.isMarkedNullable(), o0, new RawSubstitution.eraseInflexibleBasedOnClassDescriptor.2(f0, this, t0, a0)), Boolean.TRUE);
    }

    public static final Pair access$eraseInflexibleBasedOnClassDescriptor(h h0, T t0, kotlin.reflect.jvm.internal.impl.descriptors.f f0, a a0) {
        return h0.a(t0, f0, a0);
    }

    public final L b(L l0, a a0) {
        kotlin.reflect.jvm.internal.impl.descriptors.h h0 = l0.getConstructor().getDeclarationDescriptor();
        if(h0 instanceof v0) {
            a a1 = a0.markIsRaw(true);
            return this.b(this.b.getErasedUpperBound(((v0)h0), a1), a0);
        }
        if(!(h0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.f)) {
            throw new IllegalStateException(("Unexpected declaration kind: " + h0).toString());
        }
        kotlin.reflect.jvm.internal.impl.descriptors.h h1 = I.upperIfFlexible(l0).getConstructor().getDeclarationDescriptor();
        if(!(h1 instanceof kotlin.reflect.jvm.internal.impl.descriptors.f)) {
            throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + h1 + "\" while for lower it\'s \"" + h0 + '\"').toString());
        }
        Pair pair0 = this.a(I.lowerIfFlexible(l0), ((kotlin.reflect.jvm.internal.impl.descriptors.f)h0), h.c);
        T t0 = (T)pair0.component1();
        Pair pair1 = this.a(I.upperIfFlexible(l0), ((kotlin.reflect.jvm.internal.impl.descriptors.f)h1), h.d);
        T t1 = (T)pair1.component1();
        return !((Boolean)pair0.component2()).booleanValue() && !((Boolean)pair1.component2()).booleanValue() ? KotlinTypeFactory.flexibleType(t0, t1) : new RawTypeImpl(t0, t1);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.K0
    public E0 get(L l0) {
        return this.get(l0);
    }

    public G0 get(L l0) {
        A.checkNotNullParameter(l0, "key");
        return new G0(this.b(l0, new a(TypeUsage.COMMON, null, false, false, null, null, 62, null)));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.K0
    public boolean isEmpty() {
        return false;
    }
}

