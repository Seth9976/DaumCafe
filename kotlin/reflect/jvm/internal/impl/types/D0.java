package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.HashSet;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.d;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.r;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.n;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.m;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import v8.g;

public final class d0 {
    public static final c0 Companion;
    public final h0 a;
    public final boolean b;

    static {
        d0.Companion = new c0(null);
        new d0(g0.INSTANCE, false);
    }

    public d0(h0 h00, boolean z) {
        A.checkNotNullParameter(h00, "reportStrategy");
        super();
        this.a = h00;
        this.b = z;
    }

    public final void a(i i0, i i1) {
        HashSet hashSet0 = new HashSet();
        for(Object object0: i0) {
            hashSet0.add(((d)object0).getFqName());
        }
        for(Object object1: i1) {
            d d0 = (d)object1;
            if(hashSet0.contains(d0.getFqName())) {
                ((g0)this.a).repeatedAnnotation(d0);
            }
        }
    }

    public final T b(f0 f00, m0 m00, boolean z, int v, boolean z1) {
        T t0 = ((m)f00.getDescriptor()).getUnderlyingType();
        E0 e00 = this.c(new G0(Variance.INVARIANT, t0), f00, null, v);
        L l0 = e00.getType();
        A.checkNotNullExpressionValue(l0, "expandedProjection.type");
        T t1 = L0.asSimpleType(l0);
        if(N.isError(t1)) {
            return t1;
        }
        e00.getProjectionKind();
        this.a(t1.getAnnotations(), kotlin.reflect.jvm.internal.impl.types.m.getAnnotations(m00));
        if(!N.isError(t1)) {
            t1 = L0.replace$default(t1, null, (N.isError(t1) ? t1.getAttributes() : m00.add(t1.getAttributes())), 1, null);
        }
        T t2 = R0.makeNullableIfNeeded(t1, z);
        A.checkNotNullExpressionValue(t2, "expandedType.combineAttr…fNeeded(it, isNullable) }");
        if(z1) {
            x0 x00 = ((AbstractTypeAliasDescriptor)f00.getDescriptor()).getTypeConstructor();
            A.checkNotNullExpressionValue(x00, "descriptor.typeConstructor");
            return X.withAbbreviation(t2, KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(m00, x00, f00.getArguments(), z, n.INSTANCE));
        }
        return t2;
    }

    public final E0 c(E0 e00, f0 f00, v0 v00, int v) {
        Variance variance3;
        c0.access$assertRecursionDepth(d0.Companion, v, f00.getDescriptor());
        if(e00.isStarProjection()) {
            A.checkNotNull(v00);
            E0 e01 = R0.makeStarProjection(v00);
            A.checkNotNullExpressionValue(e01, "makeStarProjection(typeParameterDescriptor!!)");
            return e01;
        }
        L l0 = e00.getType();
        A.checkNotNullExpressionValue(l0, "underlyingProjection.type");
        E0 e02 = f00.getReplacement(l0.getConstructor());
        h0 h00 = this.a;
        if(e02 == null) {
            U0 u00 = e00.getType().unwrap();
            if(!kotlin.reflect.jvm.internal.impl.types.A.isDynamic(u00)) {
                T t0 = L0.asSimpleType(u00);
                if(!N.isError(t0) && TypeUtilsKt.requiresTypeAliasExpansion(t0)) {
                    int v1 = 0;
                    x0 x00 = t0.getConstructor();
                    h h0 = x00.getDeclarationDescriptor();
                    x00.getParameters().size();
                    t0.getArguments().size();
                    if(!(h0 instanceof v0)) {
                        if(h0 instanceof u0) {
                            if(f00.isRecursion(((u0)h0))) {
                                ((g0)h00).recursiveTypeAlias(((u0)h0));
                                String s = ((r)(((u0)h0))).getName().toString();
                                A.checkNotNullExpressionValue(s, "typeDescriptor.name.toString()");
                                g g0 = v8.i.createErrorType(ErrorTypeKind.RECURSIVE_TYPE_ALIAS, new String[]{s});
                                return new G0(Variance.INVARIANT, g0);
                            }
                            Iterable iterable0 = t0.getArguments();
                            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                            for(Object object0: iterable0) {
                                if(v1 < 0) {
                                    kotlin.collections.h0.throwIndexOverflow();
                                }
                                arrayList0.add(this.c(((E0)object0), f00, ((v0)x00.getParameters().get(v1)), v + 1));
                                ++v1;
                            }
                            T t1 = this.b(f0.Companion.create(f00, ((u0)h0), arrayList0), t0.getAttributes(), t0.isMarkedNullable(), v + 1, false);
                            T t2 = this.d(t0, f00, v);
                            if(!kotlin.reflect.jvm.internal.impl.types.A.isDynamic(t1)) {
                                t1 = X.withAbbreviation(t1, t2);
                            }
                            return new G0(e00.getProjectionKind(), t1);
                        }
                        T t3 = this.d(t0, f00, v);
                        O0 o00 = O0.create(t3);
                        A.checkNotNullExpressionValue(o00, "create(substitutedType)");
                        for(Object object1: t3.getArguments()) {
                            if(v1 < 0) {
                                kotlin.collections.h0.throwIndexOverflow();
                            }
                            if(!((E0)object1).isStarProjection()) {
                                L l1 = ((E0)object1).getType();
                                A.checkNotNullExpressionValue(l1, "substitutedArgument.type");
                                if(!TypeUtilsKt.containsTypeAliasParameters(l1)) {
                                    E0 e03 = (E0)t0.getArguments().get(v1);
                                    v0 v01 = (v0)t0.getConstructor().getParameters().get(v1);
                                    if(this.b) {
                                        L l2 = e03.getType();
                                        A.checkNotNullExpressionValue(l2, "unsubstitutedArgument.type");
                                        L l3 = ((E0)object1).getType();
                                        A.checkNotNullExpressionValue(l3, "substitutedArgument.type");
                                        A.checkNotNullExpressionValue(v01, "typeParameter");
                                        ((g0)h00).boundsViolationInSubstitution(o00, l2, l3, v01);
                                    }
                                }
                            }
                            ++v1;
                        }
                        return new G0(e00.getProjectionKind(), t3);
                    }
                }
            }
            return e00;
        }
        if(e02.isStarProjection()) {
            A.checkNotNull(v00);
            E0 e04 = R0.makeStarProjection(v00);
            A.checkNotNullExpressionValue(e04, "makeStarProjection(typeParameterDescriptor!!)");
            return e04;
        }
        U0 u01 = e02.getType().unwrap();
        Variance variance0 = e02.getProjectionKind();
        A.checkNotNullExpressionValue(variance0, "argument.projectionKind");
        Variance variance1 = e00.getProjectionKind();
        A.checkNotNullExpressionValue(variance1, "underlyingProjection.projectionKind");
        if(variance1 != variance0) {
            Variance variance2 = Variance.INVARIANT;
            if(variance1 != variance2) {
                if(variance0 == variance2) {
                    variance0 = variance1;
                }
                else {
                    ((g0)h00).conflictingProjection(f00.getDescriptor(), v00, u01);
                }
            }
        }
        if(v00 == null) {
            variance3 = Variance.INVARIANT;
        }
        else {
            variance3 = v00.getVariance();
            if(variance3 == null) {
                variance3 = Variance.INVARIANT;
            }
        }
        A.checkNotNullExpressionValue(variance3, "typeParameterDescriptor?…nce ?: Variance.INVARIANT");
        if(variance3 != variance0) {
            Variance variance4 = Variance.INVARIANT;
            if(variance3 != variance4) {
                if(variance0 == variance4) {
                    variance0 = variance4;
                }
                else {
                    ((g0)h00).conflictingProjection(f00.getDescriptor(), v00, u01);
                }
            }
        }
        this.a(l0.getAnnotations(), u01.getAnnotations());
        if(u01 instanceof z) {
            m0 m00 = l0.getAttributes();
            return N.isError(((z)u01)) ? new G0(variance0, ((z)u01).replaceAttributes(((z)u01).getAttributes())) : new G0(variance0, ((z)u01).replaceAttributes(m00.add(((z)u01).getAttributes())));
        }
        T t4 = R0.makeNullableIfNeeded(L0.asSimpleType(u01), l0.isMarkedNullable());
        A.checkNotNullExpressionValue(t4, "makeNullableIfNeeded(thi…romType.isMarkedNullable)");
        m0 m01 = l0.getAttributes();
        if(!N.isError(t4)) {
            t4 = L0.replace$default(t4, null, (N.isError(t4) ? t4.getAttributes() : m01.add(t4.getAttributes())), 1, null);
        }
        return new G0(variance0, t4);
    }

    public final T d(T t0, f0 f00, int v) {
        x0 x00 = t0.getConstructor();
        Iterable iterable0 = t0.getArguments();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        int v1 = 0;
        for(Object object0: iterable0) {
            if(v1 < 0) {
                kotlin.collections.h0.throwIndexOverflow();
            }
            E0 e00 = this.c(((E0)object0), f00, ((v0)x00.getParameters().get(v1)), v + 1);
            if(!e00.isStarProjection()) {
                e00 = new G0(e00.getProjectionKind(), R0.makeNullableIfNeeded(e00.getType(), ((E0)object0).getType().isMarkedNullable()));
            }
            arrayList0.add(e00);
            ++v1;
        }
        return L0.replace$default(t0, arrayList0, null, 2, null);
    }

    public final T expand(f0 f00, m0 m00) {
        A.checkNotNullParameter(f00, "typeAliasExpansion");
        A.checkNotNullParameter(m00, "attributes");
        return this.b(f00, m00, false, 0, true);
    }
}

