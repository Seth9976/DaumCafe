package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.U0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.load.java.F;
import kotlin.reflect.jvm.internal.impl.types.P0;
import x8.g;

public abstract class u {
    public static final Object a(Set set0, Enum enum0, Enum enum1, Enum enum2, boolean z) {
        Enum enum3;
        if(z) {
            if(set0.contains(enum0)) {
                enum3 = enum0;
            }
            else {
                enum3 = set0.contains(enum1) ? enum1 : null;
            }
            if(A.areEqual(enum3, enum0) && A.areEqual(enum2, enum1)) {
                return null;
            }
            return enum2 == null ? enum3 : enum2;
        }
        if(enum2 != null) {
            Set set1 = s0.toSet(U0.plus(set0, enum2));
            if(set1 != null) {
                set0 = set1;
            }
        }
        return s0.singleOrNull(set0);
    }

    public static final h computeQualifiersForOverride(h h0, Collection collection0, boolean z, boolean z1, boolean z2) {
        NullabilityQualifier nullabilityQualifier5;
        NullabilityQualifier nullabilityQualifier0;
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(collection0, "superQualifiers");
        ArrayList arrayList0 = new ArrayList();
        Iterator iterator0 = collection0.iterator();
        while(true) {
            nullabilityQualifier0 = null;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object0 = iterator0.next();
            h h1 = (h)object0;
            if(!h1.isNullabilityQualifierForWarning()) {
                nullabilityQualifier0 = h1.getNullability();
            }
            if(nullabilityQualifier0 != null) {
                arrayList0.add(nullabilityQualifier0);
            }
        }
        Set set0 = s0.toSet(arrayList0);
        NullabilityQualifier nullabilityQualifier1 = h0.isNullabilityQualifierForWarning() ? null : h0.getNullability();
        NullabilityQualifier nullabilityQualifier2 = nullabilityQualifier1 == NullabilityQualifier.FORCE_FLEXIBILITY ? NullabilityQualifier.FORCE_FLEXIBILITY : ((NullabilityQualifier)u.a(set0, NullabilityQualifier.NOT_NULL, NullabilityQualifier.NULLABLE, nullabilityQualifier1, z));
        if(nullabilityQualifier2 == null) {
            ArrayList arrayList1 = new ArrayList();
            for(Object object1: collection0) {
                NullabilityQualifier nullabilityQualifier3 = ((h)object1).getNullability();
                if(nullabilityQualifier3 != null) {
                    arrayList1.add(nullabilityQualifier3);
                }
            }
            Set set1 = s0.toSet(arrayList1);
            NullabilityQualifier nullabilityQualifier4 = h0.getNullability();
            nullabilityQualifier5 = NullabilityQualifier.FORCE_FLEXIBILITY;
            if(nullabilityQualifier4 != nullabilityQualifier5) {
                nullabilityQualifier5 = (NullabilityQualifier)u.a(set1, NullabilityQualifier.NOT_NULL, NullabilityQualifier.NULLABLE, nullabilityQualifier4, z);
            }
        }
        else {
            nullabilityQualifier5 = nullabilityQualifier2;
        }
        ArrayList arrayList2 = new ArrayList();
        for(Object object2: collection0) {
            MutabilityQualifier mutabilityQualifier0 = ((h)object2).getMutability();
            if(mutabilityQualifier0 != null) {
                arrayList2.add(mutabilityQualifier0);
            }
        }
        MutabilityQualifier mutabilityQualifier1 = (MutabilityQualifier)u.a(s0.toSet(arrayList2), MutabilityQualifier.MUTABLE, MutabilityQualifier.READ_ONLY, h0.getMutability(), z);
        if(nullabilityQualifier5 != null && !z2 && (!z1 || nullabilityQualifier5 != NullabilityQualifier.NULLABLE)) {
            nullabilityQualifier0 = nullabilityQualifier5;
        }
        boolean z3 = false;
        boolean z4 = false;
        if(nullabilityQualifier0 == NullabilityQualifier.NOT_NULL) {
            if(h0.getDefinitelyNotNull()) {
                z3 = true;
            }
            else if(!collection0.isEmpty()) {
                for(Object object3: collection0) {
                    if(((h)object3).getDefinitelyNotNull()) {
                        z3 = true;
                        break;
                    }
                }
            }
        }
        if(nullabilityQualifier0 != null && nullabilityQualifier2 != nullabilityQualifier5) {
            z4 = true;
        }
        return new h(nullabilityQualifier0, mutabilityQualifier1, z3, z4);
    }

    public static final boolean hasEnhancedNullability(P0 p00, g g0) {
        A.checkNotNullParameter(p00, "<this>");
        A.checkNotNullParameter(g0, "type");
        A.checkNotNullExpressionValue(F.ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        return p00.hasAnnotation(g0, F.ENHANCED_NULLABILITY_ANNOTATION);
    }
}

