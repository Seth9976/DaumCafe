package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import U7.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.f;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.D;
import kotlin.reflect.jvm.internal.impl.load.java.b;
import kotlin.reflect.jvm.internal.impl.load.java.q;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import x8.g;
import x8.m;
import x8.o;

public abstract class AbstractSignatureParts {
    public AbstractSignatureParts() {
        super();
    }

    public static void a(Object object0, ArrayList arrayList0, l l0) {
        arrayList0.add(object0);
        Iterable iterable0 = (Iterable)l0.invoke(object0);
        if(iterable0 != null) {
            for(Object object1: iterable0) {
                AbstractSignatureParts.a(object1, arrayList0, l0);
            }
        }
    }

    public static final D access$extractAndMergeDefaultQualifiers(AbstractSignatureParts abstractSignatureParts0, g g0, D d0) {
        return abstractSignatureParts0.getAnnotationTypeQualifierResolver().extractAndMergeDefaultQualifiers(d0, abstractSignatureParts0.getAnnotations(g0));
    }

    public final j b(m m0) {
        List list1;
        o o0 = this.getTypeSystem();
        if(!this.isFromJava(m0)) {
            return null;
        }
        List list0 = o0.getUpperBounds(m0);
        if(!(list0 instanceof Collection) || !list0.isEmpty()) {
        alab1:
            for(Object object0: list0) {
                if(!o0.isError(((g)object0))) {
                    if(!(list0 instanceof Collection) || !list0.isEmpty()) {
                        for(Object object1: list0) {
                            if(this.c(((g)object1)) == null) {
                                continue;
                            }
                            list1 = list0;
                            goto label_29;
                        }
                    }
                    if(list0 instanceof Collection && list0.isEmpty()) {
                        break;
                    }
                    Iterator iterator2 = list0.iterator();
                    while(true) {
                        if(!iterator2.hasNext()) {
                            break alab1;
                        }
                        Object object2 = iterator2.next();
                        if(this.getEnhancedForWarnings(((g)object2)) == null) {
                            continue;
                        }
                        list1 = new ArrayList();
                        for(Object object3: list0) {
                            g g0 = this.getEnhancedForWarnings(((g)object3));
                            if(g0 != null) {
                                ((ArrayList)list1).add(g0);
                            }
                        }
                    label_29:
                        if(!(list1 instanceof Collection) || !list1.isEmpty()) {
                            for(Object object4: list1) {
                                if(!o0.isNullableType(((g)object4))) {
                                    return list1 == list0 ? new j(NullabilityQualifier.NOT_NULL, false) : new j(NullabilityQualifier.NOT_NULL, true);
                                }
                                if(false) {
                                    break;
                                }
                            }
                        }
                        return list1 == list0 ? new j(NullabilityQualifier.NULLABLE, false) : new j(NullabilityQualifier.NULLABLE, true);
                    }
                }
                if(false) {
                    break;
                }
            }
        }
        return null;
    }

    public final NullabilityQualifier c(g g0) {
        o o0 = this.getTypeSystem();
        if(o0.isMarkedNullable(o0.lowerBoundIfFlexible(g0))) {
            return NullabilityQualifier.NULLABLE;
        }
        return o0.isMarkedNullable(o0.upperBoundIfFlexible(g0)) ? null : NullabilityQualifier.NOT_NULL;
    }

    public final l computeIndexedQualifiers(g g0, Iterable iterable0, r r0, boolean z) {
        Object object4;
        MutabilityQualifier mutabilityQualifier1;
        NullabilityQualifier nullabilityQualifier1;
        j j4;
        j j3;
        m m1;
        Iterable iterable2;
        h h0;
        int v;
        A.checkNotNullParameter(g0, "<this>");
        A.checkNotNullParameter(iterable0, "overrides");
        ArrayList arrayList0 = this.d(g0);
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList1.add(this.d(((g)object0)));
        }
        if(this.isCovariant() && (!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty())) {
            for(Object object1: iterable0) {
                if(this.isEqual(g0, ((g)object1))) {
                    continue;
                }
                v = 1;
                goto label_17;
            }
        }
        v = arrayList0.size();
    label_17:
        h[] arr_h = new h[v];
        int v1 = 0;
        while(v1 < v) {
            a a0 = (a)arrayList0.get(v1);
            if(a0.getType() == null) {
                m m0 = a0.getTypeParameterForArgument();
                if((m0 == null ? null : this.getTypeSystem().getVariance(m0)) == TypeVariance.IN) {
                    h0 = h.Companion.getNONE();
                }
            }
            else {
                boolean z1 = a0.getTypeParameterForArgument() == null;
                g g1 = a0.getType();
                if(g1 == null) {
                    iterable2 = h0.emptyList();
                }
                else {
                    Iterable iterable1 = this.getAnnotations(g1);
                    if(iterable1 != null) {
                        iterable2 = iterable1;
                    }
                }
                o o0 = this.getTypeSystem();
                g g2 = a0.getType();
                if(g2 == null) {
                    m1 = null;
                }
                else {
                    x8.l l0 = o0.typeConstructor(g2);
                    if(l0 != null) {
                        m1 = o0.getTypeParameterClassifier(l0);
                    }
                }
                boolean z2 = this.getContainerApplicabilityType() == AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS;
                if(z1) {
                    if(!z2 && this.getEnableImprovementsInStrictMode()) {
                        g g3 = a0.getType();
                        if(g3 != null && this.isArrayOrPrimitiveArray(g3)) {
                            Iterable iterable3 = this.getContainerAnnotations();
                            ArrayList arrayList2 = new ArrayList();
                            for(Object object2: iterable3) {
                                if(!this.getAnnotationTypeQualifierResolver().isTypeUseAnnotation(object2)) {
                                    arrayList2.add(object2);
                                }
                            }
                            iterable2 = s0.plus(arrayList2, iterable2);
                            goto label_58;
                        }
                    }
                    iterable2 = s0.plus(this.getContainerAnnotations(), iterable2);
                }
            label_58:
                MutabilityQualifier mutabilityQualifier0 = this.getAnnotationTypeQualifierResolver().extractMutability(iterable2);
                j j0 = this.getAnnotationTypeQualifierResolver().extractNullability(iterable2, new AbstractSignatureParts.extractQualifiersFromAnnotations.annotationsNullability.1(this, a0));
                if(j0 == null) {
                    D d0 = a0.getDefaultQualifiers();
                    q q0 = d0 == null ? null : d0.get((z1 || z2 ? this.getContainerApplicabilityType() : AnnotationQualifierApplicabilityType.TYPE_USE));
                    j j1 = m1 == null ? null : this.b(m1);
                    if(j1 == null) {
                        j3 = q0 == null ? null : q0.getNullabilityQualifier();
                    }
                    else {
                        j j2 = j.copy$default(j1, NullabilityQualifier.NOT_NULL, false, 2, null);
                        if(j2 != null) {
                            j3 = j2;
                        }
                    }
                    boolean z3 = (j1 == null ? null : j1.getQualifier()) == NullabilityQualifier.NOT_NULL || m1 != null && q0 != null && q0.getDefinitelyNotNull();
                    m m2 = a0.getTypeParameterForArgument();
                    if(m2 == null) {
                        j4 = null;
                    }
                    else {
                        j4 = this.b(m2);
                        if(j4 == null) {
                            j4 = null;
                        }
                        else if(j4.getQualifier() == NullabilityQualifier.NULLABLE) {
                            j4 = j.copy$default(j4, NullabilityQualifier.FORCE_FLEXIBILITY, false, 2, null);
                        }
                    }
                    if(j4 != null) {
                        if(j3 == null) {
                            j3 = j4;
                        }
                        else if((!j4.isForWarningOnly() || j3.isForWarningOnly()) && (!j4.isForWarningOnly() && j3.isForWarningOnly() || j4.getQualifier().compareTo(j3.getQualifier()) >= 0 && j4.getQualifier().compareTo(j3.getQualifier()) > 0)) {
                            j3 = j4;
                        }
                    }
                    h0 = new h((j3 == null ? null : j3.getQualifier()), mutabilityQualifier0, z3, j3 != null && j3.isForWarningOnly());
                }
                else {
                    h0 = new h(j0.getQualifier(), mutabilityQualifier0, j0.getQualifier() == NullabilityQualifier.NOT_NULL && m1 != null, j0.isForWarningOnly());
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for(Object object3: arrayList1) {
                a a1 = (a)s0.getOrNull(((List)object3), v1);
                if(a1 == null) {
                    object4 = null;
                }
                else {
                    g g4 = a1.getType();
                    if(g4 != null) {
                        NullabilityQualifier nullabilityQualifier0 = this.c(g4);
                        if(nullabilityQualifier0 == null) {
                            g g5 = this.getEnhancedForWarnings(g4);
                            nullabilityQualifier1 = g5 == null ? null : this.c(g5);
                        }
                        else {
                            nullabilityQualifier1 = nullabilityQualifier0;
                        }
                        o o1 = this.getTypeSystem();
                        f f0 = f.INSTANCE;
                        if(f0.isReadOnly(this.getFqNameUnsafe(o1.lowerBoundIfFlexible(g4)))) {
                            mutabilityQualifier1 = MutabilityQualifier.READ_ONLY;
                        }
                        else {
                            mutabilityQualifier1 = f0.isMutable(this.getFqNameUnsafe(o1.upperBoundIfFlexible(g4))) ? MutabilityQualifier.MUTABLE : null;
                        }
                        object4 = new h(nullabilityQualifier1, mutabilityQualifier1, this.getTypeSystem().isDefinitelyNotNullType(g4) || this.isNotNullTypeParameterCompat(g4), nullabilityQualifier1 != nullabilityQualifier0);
                    }
                }
                if(object4 != null) {
                    arrayList3.add(object4);
                }
            }
            arr_h[v1] = u.computeQualifiersForOverride(h0, arrayList3, v1 == 0 && this.isCovariant(), v1 == 0 && this.getContainerIsVarargParameter(), z);
            ++v1;
        }
        return new l(arr_h) {
            final h[] $computedResult;
            final r $predefined;

            {
                this.$predefined = r0;
                this.$computedResult = arr_h;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }

            public final h invoke(int v) {
                r r0 = this.$predefined;
                if(r0 != null) {
                    Map map0 = r0.getMap();
                    if(map0 != null) {
                        h h0 = (h)map0.get(v);
                        if(h0 != null) {
                            return h0;
                        }
                    }
                }
                return v < 0 || v > b0.getLastIndex(this.$computedResult) ? h.Companion.getNONE() : this.$computedResult[v];
            }
        };
    }

    public final ArrayList d(g g0) {
        o o0 = this.getTypeSystem();
        D d0 = this.getContainerDefaultTypeQualifiers();
        a a0 = new a(g0, this.getAnnotationTypeQualifierResolver().extractAndMergeDefaultQualifiers(d0, this.getAnnotations(g0)), null);
        AbstractSignatureParts.toIndexed.1.1 abstractSignatureParts$toIndexed$1$10 = new AbstractSignatureParts.toIndexed.1.1(this, o0);
        ArrayList arrayList0 = new ArrayList(1);
        AbstractSignatureParts.a(a0, arrayList0, abstractSignatureParts$toIndexed$1$10);
        return arrayList0;
    }

    public abstract boolean forceWarning(Object arg1, g arg2);

    public abstract b getAnnotationTypeQualifierResolver();

    public abstract Iterable getAnnotations(g arg1);

    public abstract Iterable getContainerAnnotations();

    public abstract AnnotationQualifierApplicabilityType getContainerApplicabilityType();

    public abstract D getContainerDefaultTypeQualifiers();

    public abstract boolean getContainerIsVarargParameter();

    public abstract boolean getEnableImprovementsInStrictMode();

    public abstract g getEnhancedForWarnings(g arg1);

    public boolean getForceOnlyHeadTypeConstructor() [...] // Inlined contents

    public abstract kotlin.reflect.jvm.internal.impl.name.f getFqNameUnsafe(g arg1);

    public abstract boolean getSkipRawTypeArguments();

    public abstract o getTypeSystem();

    public abstract boolean isArrayOrPrimitiveArray(g arg1);

    public abstract boolean isCovariant();

    public abstract boolean isEqual(g arg1, g arg2);

    public abstract boolean isFromJava(m arg1);

    public boolean isNotNullTypeParameterCompat(g g0) {
        A.checkNotNullParameter(g0, "<this>");
        return false;
    }
}

