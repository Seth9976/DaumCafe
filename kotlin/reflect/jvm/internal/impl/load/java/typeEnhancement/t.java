package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.g;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.load.java.F;
import kotlin.reflect.jvm.internal.impl.types.L;

public abstract class t {
    public static final c a;
    public static final c b;

    static {
        A.checkNotNullExpressionValue(F.ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        t.a = new c(F.ENHANCED_NULLABILITY_ANNOTATION);
        A.checkNotNullExpressionValue(F.ENHANCED_MUTABILITY_ANNOTATION, "ENHANCED_MUTABILITY_ANNOTATION");
        t.b = new c(F.ENHANCED_MUTABILITY_ANNOTATION);
    }

    public static final i access$compositeAnnotationsOrSingle(List list0) {
        switch(list0.size()) {
            case 0: {
                throw new IllegalStateException("At least one Annotations object expected");
            }
            case 1: {
                return (i)s0.single(list0);
            }
            default: {
                return new CompositeAnnotations(s0.toList(list0));
            }
        }
    }

    public static final h access$enhanceMutability(h h0, kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.h h1, TypeComponentPosition typeComponentPosition0) {
        g g0 = g.INSTANCE;
        if(q.shouldEnhance(typeComponentPosition0) && h0 instanceof f) {
            if(h1.getMutability() == MutabilityQualifier.READ_ONLY && typeComponentPosition0 == TypeComponentPosition.FLEXIBLE_LOWER && g0.isMutable(((f)h0))) {
                return g0.convertMutableToReadOnly(((f)h0));
            }
            if(h1.getMutability() == MutabilityQualifier.MUTABLE && typeComponentPosition0 == TypeComponentPosition.FLEXIBLE_UPPER && g0.isReadOnly(((f)h0))) {
                return g0.convertReadOnlyToMutable(((f)h0));
            }
        }
        return null;
    }

    public static final c access$getENHANCED_MUTABILITY_ANNOTATIONS$p() {
        return t.b;
    }

    public static final Boolean access$getEnhancedNullability(kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.h h0, TypeComponentPosition typeComponentPosition0) {
        if(q.shouldEnhance(typeComponentPosition0)) {
            NullabilityQualifier nullabilityQualifier0 = h0.getNullability();
            switch((nullabilityQualifier0 == null ? -1 : s.$EnumSwitchMapping$0[nullabilityQualifier0.ordinal()])) {
                case 1: {
                    return true;
                }
                case 2: {
                    return false;
                }
                default: {
                    return null;
                }
            }
        }
        return null;
    }

    public static final i getENHANCED_NULLABILITY_ANNOTATIONS() {
        return t.a;
    }

    public static final boolean hasEnhancedNullability(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        return u.hasEnhancedNullability(kotlin.reflect.jvm.internal.impl.types.checker.t.INSTANCE, l0);
    }
}

