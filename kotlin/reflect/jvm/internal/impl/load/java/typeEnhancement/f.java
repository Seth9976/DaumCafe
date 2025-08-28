package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import U7.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.c;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.d;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.E;
import kotlin.reflect.jvm.internal.impl.types.I;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.R0;
import kotlin.reflect.jvm.internal.impl.types.S;
import kotlin.reflect.jvm.internal.impl.types.T0;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.U0;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.X;
import kotlin.reflect.jvm.internal.impl.types.m0;
import kotlin.reflect.jvm.internal.impl.types.n0;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.x0;

public final class f {
    public final d a;

    public f(d d0) {
        A.checkNotNullParameter(d0, "javaResolverSettings");
        super();
        this.a = d0;
    }

    public final e a(T t0, l l0, int v, TypeComponentPosition typeComponentPosition0, boolean z, boolean z1) {
        E0 e01;
        kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.d d0;
        int v3;
        x0 x00;
        int v1 = !z1 || !z ? 1 : 0;
        if(!q.shouldEnhance(typeComponentPosition0) && t0.getArguments().isEmpty()) {
            return new e(null, 1, false);
        }
        h h0 = t0.getConstructor().getDeclarationDescriptor();
        if(h0 == null) {
            return new e(null, 1, false);
        }
        kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.h h1 = (kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.h)l0.invoke(v);
        h h2 = t.access$enhanceMutability(h0, h1, typeComponentPosition0);
        Boolean boolean0 = t.access$getEnhancedNullability(h1, typeComponentPosition0);
        if(h2 == null) {
            x00 = t0.getConstructor();
        }
        else {
            x00 = h2.getTypeConstructor();
            if(x00 == null) {
                x00 = t0.getConstructor();
            }
        }
        A.checkNotNullExpressionValue(x00, "enhancedClassifier?.typeConstructor ?: constructor");
        int v2 = v + 1;
        Iterable iterable0 = t0.getArguments();
        List list0 = x00.getParameters();
        A.checkNotNullExpressionValue(list0, "typeConstructor.parameters");
        Iterator iterator0 = iterable0.iterator();
        Iterator iterator1 = list0.iterator();
        ArrayList arrayList0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), i0.collectionSizeOrDefault(list0, 10)));
        while(iterator0.hasNext() && iterator1.hasNext()) {
            Object object0 = iterator0.next();
            Object object1 = iterator1.next();
            v0 v00 = (v0)object1;
            E0 e00 = (E0)object0;
            if(v1 == 0) {
                v3 = 0;
                d0 = new kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.d(null, 0);
            }
            else {
                v3 = v1;
                if(!e00.isStarProjection()) {
                    d0 = this.b(e00.getType().unwrap(), l0, v2, z1);
                }
                else if(((kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.h)l0.invoke(v2)).getNullability() == NullabilityQualifier.FORCE_FLEXIBILITY) {
                    U0 u00 = e00.getType().unwrap();
                    d0 = new kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.d(KotlinTypeFactory.flexibleType(I.lowerIfFlexible(u00).makeNullableAsSpecified(false), I.upperIfFlexible(u00).makeNullableAsSpecified(true)), 1);
                }
                else {
                    d0 = new kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.d(null, 1);
                }
            }
            v2 += d0.getSubtreeSize();
            if(d0.getType() != null) {
                Variance variance0 = e00.getProjectionKind();
                A.checkNotNullExpressionValue(variance0, "arg.projectionKind");
                e01 = TypeUtilsKt.createProjection(d0.getType(), variance0, v00);
            }
            else if(h2 == null || e00.isStarProjection()) {
                e01 = h2 == null ? null : R0.makeStarProjection(v00);
            }
            else {
                L l1 = e00.getType();
                A.checkNotNullExpressionValue(l1, "arg.type");
                Variance variance1 = e00.getProjectionKind();
                A.checkNotNullExpressionValue(variance1, "arg.projectionKind");
                e01 = TypeUtilsKt.createProjection(l1, variance1, v00);
            }
            arrayList0.add(e01);
            v1 = v3;
        }
        int v4 = v2 - v;
        if(h2 == null && boolean0 == null) {
            if(!arrayList0.isEmpty()) {
                for(Object object2: arrayList0) {
                    if(((E0)object2) == null) {
                        continue;
                    }
                    goto label_67;
                }
            }
            return new e(null, v4, false);
        }
    label_67:
        i i0 = t0.getAnnotations();
        i[] arr_i = new i[3];
        boolean z2 = false;
        arr_i[0] = i0;
        arr_i[1] = h2 == null ? null : t.access$getENHANCED_MUTABILITY_ANNOTATIONS$p();
        arr_i[2] = boolean0 == null ? null : t.getENHANCED_NULLABILITY_ANNOTATIONS();
        m0 m00 = n0.toDefaultAttributes(t.access$compositeAnnotationsOrSingle(h0.listOfNotNull(arr_i)));
        Iterable iterable1 = t0.getArguments();
        Iterator iterator3 = arrayList0.iterator();
        Iterator iterator4 = iterable1.iterator();
        ArrayList arrayList1 = new ArrayList(Math.min(i0.collectionSizeOrDefault(arrayList0, 10), i0.collectionSizeOrDefault(iterable1, 10)));
        while(iterator3.hasNext() && iterator4.hasNext()) {
            Object object3 = iterator3.next();
            Object object4 = iterator4.next();
            E0 e02 = (E0)object4;
            E0 e03 = (E0)object3;
            if(e03 != null) {
                e02 = e03;
            }
            arrayList1.add(e02);
        }
        T t1 = KotlinTypeFactory.simpleType$default(m00, x00, arrayList1, (boolean0 == null ? t0.isMarkedNullable() : boolean0.booleanValue()), null, 16, null);
        if(h1.getDefinitelyNotNull()) {
            t1 = ((c)this.a).getCorrectNullabilityForNotNullTypeParameter() ? X.makeSimpleTypeDefinitelyNotNullOrNotNull(t1, true) : new kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.i(t1);
        }
        if(boolean0 != null && h1.isNullabilityQualifierForWarning()) {
            z2 = true;
        }
        return new e(t1, v4, z2);
    }

    public final kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.d b(U0 u00, l l0, int v, boolean z) {
        U0 u01;
        L l1 = null;
        if(N.isError(u00)) {
            return new kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.d(null, 1);
        }
        if(u00 instanceof E) {
            e e0 = this.a(((E)u00).getLowerBound(), l0, v, TypeComponentPosition.FLEXIBLE_LOWER, u00 instanceof S, z);
            e e1 = this.a(((E)u00).getUpperBound(), l0, v, TypeComponentPosition.FLEXIBLE_UPPER, u00 instanceof S, z);
            e0.getSubtreeSize();
            e1.getSubtreeSize();
            if(e0.getType() != null || e1.getType() != null) {
                if(!e0.getForWarnings() && !e1.getForWarnings()) {
                    return u00 instanceof S ? new kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.d(new RawTypeImpl((e0.getType() == null ? ((E)u00).getLowerBound() : e0.getType()), (e1.getType() == null ? ((E)u00).getUpperBound() : e1.getType())), e0.getSubtreeSize()) : new kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.d(KotlinTypeFactory.flexibleType((e0.getType() == null ? ((E)u00).getLowerBound() : e0.getType()), (e1.getType() == null ? ((E)u00).getUpperBound() : e1.getType())), e0.getSubtreeSize());
                }
                T t0 = e1.getType();
                if(t0 == null) {
                    u01 = e0.getType();
                    A.checkNotNull(u01);
                }
                else {
                    u01 = KotlinTypeFactory.flexibleType((e0.getType() == null ? t0 : e0.getType()), t0);
                    if(u01 == null) {
                        u01 = e0.getType();
                        A.checkNotNull(u01);
                    }
                }
                l1 = T0.wrapEnhancement(u00, u01);
            }
            return new kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.d(l1, e0.getSubtreeSize());
        }
        if(!(u00 instanceof T)) {
            throw new NoWhenBranchMatchedException();
        }
        e e2 = this.a(((T)u00), l0, v, TypeComponentPosition.INFLEXIBLE, false, z);
        return e2.getForWarnings() ? new kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.d(T0.wrapEnhancement(u00, e2.getType()), e2.getSubtreeSize()) : new kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.d(e2.getType(), e2.getSubtreeSize());
    }

    public final L enhance(L l0, l l1, boolean z) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(l1, "qualifiers");
        return this.b(l0.unwrap(), l1, 0, z).getType();
    }
}

