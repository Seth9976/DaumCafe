package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import U7.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.b;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.e;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.G0;
import kotlin.reflect.jvm.internal.impl.types.I;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.L0;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.O0;
import kotlin.reflect.jvm.internal.impl.types.R0;
import kotlin.reflect.jvm.internal.impl.types.T0;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.U0;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.x0;

public abstract class CapturedTypeApproximationKt {
    public static final L a(L l0, ArrayList arrayList0) {
        G0 g00;
        l0.getArguments().size();
        arrayList0.size();
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
        for(Object object0: arrayList0) {
            d d0 = (d)object0;
            d0.isConsistent();
            if(A.areEqual(d0.getInProjection(), d0.getOutProjection())) {
                g00 = new G0(d0.getInProjection());
            }
            else {
                Variance variance0 = d0.getTypeParameter().getVariance();
                Variance variance1 = Variance.IN_VARIANCE;
                if(variance0 != variance1) {
                    if(n.isNothing(d0.getInProjection()) && d0.getTypeParameter().getVariance() != variance1) {
                        g00 = new G0((Variance.OUT_VARIANCE == d0.getTypeParameter().getVariance() ? Variance.INVARIANT : Variance.OUT_VARIANCE), d0.getOutProjection());
                    }
                    else if(n.isNullableAny(d0.getOutProjection())) {
                        if(variance1 == d0.getTypeParameter().getVariance()) {
                            variance1 = Variance.INVARIANT;
                        }
                        g00 = new G0(variance1, d0.getInProjection());
                    }
                    else {
                        g00 = new G0((Variance.OUT_VARIANCE == d0.getTypeParameter().getVariance() ? Variance.INVARIANT : Variance.OUT_VARIANCE), d0.getOutProjection());
                    }
                }
            }
            arrayList1.add(g00);
        }
        return L0.replace$default(l0, arrayList1, null, null, 6, null);
    }

    public static final a approximateCapturedTypes(L l0) {
        d d0;
        boolean z;
        A.checkNotNullParameter(l0, "type");
        if(I.isFlexible(l0)) {
            a a0 = CapturedTypeApproximationKt.approximateCapturedTypes(I.lowerIfFlexible(l0));
            a a1 = CapturedTypeApproximationKt.approximateCapturedTypes(I.upperIfFlexible(l0));
            return new a(T0.inheritEnhancement(KotlinTypeFactory.flexibleType(I.lowerIfFlexible(((L)a0.getLower())), I.upperIfFlexible(((L)a1.getLower()))), l0), T0.inheritEnhancement(KotlinTypeFactory.flexibleType(I.lowerIfFlexible(((L)a0.getUpper())), I.upperIfFlexible(((L)a1.getUpper()))), l0));
        }
        x0 x00 = l0.getConstructor();
        if(e.isCaptured(l0)) {
            A.checkNotNull(x00, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
            E0 e00 = ((b)x00).getProjection();
            L l1 = e00.getType();
            A.checkNotNullExpressionValue(l1, "typeProjection.type");
            L l2 = R0.makeNullableIfNeeded(l1, l0.isMarkedNullable());
            A.checkNotNullExpressionValue(l2, "makeNullableIfNeeded(this, type.isMarkedNullable)");
            switch(kotlin.reflect.jvm.internal.impl.types.typesApproximation.b.$EnumSwitchMapping$0[e00.getProjectionKind().ordinal()]) {
                case 2: {
                    T t0 = TypeUtilsKt.getBuiltIns(l0).getNullableAnyType();
                    A.checkNotNullExpressionValue(t0, "type.builtIns.nullableAnyType");
                    return new a(l2, t0);
                }
                case 3: {
                    T t1 = TypeUtilsKt.getBuiltIns(l0).getNothingType();
                    A.checkNotNullExpressionValue(t1, "type.builtIns.nothingType");
                    L l3 = R0.makeNullableIfNeeded(t1, l0.isMarkedNullable());
                    A.checkNotNullExpressionValue(l3, "makeNullableIfNeeded(this, type.isMarkedNullable)");
                    return new a(l3, l2);
                }
                default: {
                    throw new AssertionError("Only nontrivial projections should have been captured, not: " + e00);
                }
            }
        }
        if(!l0.getArguments().isEmpty() && l0.getArguments().size() == x00.getParameters().size()) {
            ArrayList arrayList0 = new ArrayList();
            ArrayList arrayList1 = new ArrayList();
            Iterable iterable0 = l0.getArguments();
            List list0 = x00.getParameters();
            A.checkNotNullExpressionValue(list0, "typeConstructor.parameters");
            Iterator iterator0 = s0.zip(iterable0, list0).iterator();
            while(true) {
                z = true;
                if(!iterator0.hasNext()) {
                    break;
                }
                Object object0 = iterator0.next();
                E0 e01 = (E0)((Pair)object0).component1();
                v0 v00 = (v0)((Pair)object0).component2();
                A.checkNotNullExpressionValue(v00, "typeParameter");
                switch(kotlin.reflect.jvm.internal.impl.types.typesApproximation.b.$EnumSwitchMapping$0[O0.combine(v00.getVariance(), e01).ordinal()]) {
                    case 1: {
                        L l4 = e01.getType();
                        A.checkNotNullExpressionValue(l4, "type");
                        L l5 = e01.getType();
                        A.checkNotNullExpressionValue(l5, "type");
                        d0 = new d(v00, l4, l5);
                        break;
                    }
                    case 2: {
                        L l6 = e01.getType();
                        A.checkNotNullExpressionValue(l6, "type");
                        T t2 = DescriptorUtilsKt.getBuiltIns(v00).getNullableAnyType();
                        A.checkNotNullExpressionValue(t2, "typeParameter.builtIns.nullableAnyType");
                        d0 = new d(v00, l6, t2);
                        break;
                    }
                    case 3: {
                        T t3 = DescriptorUtilsKt.getBuiltIns(v00).getNothingType();
                        A.checkNotNullExpressionValue(t3, "typeParameter.builtIns.nothingType");
                        L l7 = e01.getType();
                        A.checkNotNullExpressionValue(l7, "type");
                        d0 = new d(v00, t3, l7);
                        break;
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                if(e01.isStarProjection()) {
                    arrayList0.add(d0);
                    arrayList1.add(d0);
                }
                else {
                    a a2 = CapturedTypeApproximationKt.approximateCapturedTypes(d0.getInProjection());
                    a a3 = CapturedTypeApproximationKt.approximateCapturedTypes(d0.getOutProjection());
                    a a4 = new a(new d(d0.getTypeParameter(), ((L)a2.component2()), ((L)a3.component1())), new d(d0.getTypeParameter(), ((L)a2.component1()), ((L)a3.component2())));
                    arrayList0.add(((d)a4.component1()));
                    arrayList1.add(((d)a4.component2()));
                }
            }
            if(!arrayList0.isEmpty()) {
                for(Object object1: arrayList0) {
                    if(((d)object1).isConsistent()) {
                        continue;
                    }
                    goto label_72;
                }
            }
            z = false;
        label_72:
            if(z) {
                L l8 = TypeUtilsKt.getBuiltIns(l0).getNothingType();
                A.checkNotNullExpressionValue(l8, "type.builtIns.nothingType");
                return new a(l8, CapturedTypeApproximationKt.a(l0, arrayList1));
            }
            return new a(CapturedTypeApproximationKt.a(l0, arrayList0), CapturedTypeApproximationKt.a(l0, arrayList1));
        }
        return new a(l0, l0);
    }

    public static final E0 approximateCapturedTypesIfNecessary(E0 e00, boolean z) {
        if(e00 == null) {
            return null;
        }
        if(e00.isStarProjection()) {
            return e00;
        }
        L l0 = e00.getType();
        A.checkNotNullExpressionValue(l0, "typeProjection.type");
        if(!R0.contains(l0, kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt.approximateCapturedTypesIfNecessary.1.INSTANCE)) {
            return e00;
        }
        Variance variance0 = e00.getProjectionKind();
        A.checkNotNullExpressionValue(variance0, "typeProjection.projectionKind");
        if(variance0 == Variance.OUT_VARIANCE) {
            return new G0(variance0, ((L)CapturedTypeApproximationKt.approximateCapturedTypes(l0).getUpper()));
        }
        if(z) {
            return new G0(variance0, ((L)CapturedTypeApproximationKt.approximateCapturedTypes(l0).getLower()));
        }
        O0 o00 = O0.create(new c());  // 初始化器: Lkotlin/reflect/jvm/internal/impl/types/A0;-><init>()V
        A.checkNotNullExpressionValue(o00, "create(object : TypeCons…ojection\n        }\n    })");
        return o00.substituteWithoutApproximation(e00);

        final class kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt.approximateCapturedTypesIfNecessary.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt.approximateCapturedTypesIfNecessary.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt.approximateCapturedTypesIfNecessary.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt.approximateCapturedTypesIfNecessary.1();
            }

            public kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt.approximateCapturedTypesIfNecessary.1() {
                super(1);
            }

            public final Boolean invoke(U0 u00) {
                A.checkNotNullExpressionValue(u00, "it");
                return Boolean.valueOf(e.isCaptured(u00));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((U0)object0));
            }
        }

    }
}

