package kotlin.reflect.jvm.internal.impl.descriptors;

import g8.b;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.LazyPackageViewDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.j0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.r;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.util.B;

public abstract class s {
    public static final h getTopLevelContainingClassifier(m m0) {
        A.checkNotNullParameter(m0, "<this>");
        m m1 = m0.getContainingDeclaration();
        if(m1 != null && !(m0 instanceof Z)) {
            if(!s.isTopLevelInPackage(m1)) {
                return s.getTopLevelContainingClassifier(m1);
            }
            return m1 instanceof h ? ((h)m1) : null;
        }
        return null;
    }

    public static final boolean isTopLevelInPackage(m m0) {
        A.checkNotNullParameter(m0, "<this>");
        return m0.getContainingDeclaration() instanceof Z;
    }

    public static final boolean isTypedEqualsInValueClass(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        m m0 = l0.getContainingDeclaration();
        f f0 = null;
        f f1 = m0 instanceof f ? ((f)m0) : null;
        if(f1 != null) {
            if(kotlin.reflect.jvm.internal.impl.resolve.h.isValueClass(f1)) {
                f0 = f1;
            }
            if(f0 != null) {
                T t0 = f0.getDefaultType();
                if(t0 != null) {
                    kotlin.reflect.jvm.internal.impl.types.L l1 = TypeUtilsKt.replaceArgumentsWithStarProjections(t0);
                    if(l1 != null) {
                        kotlin.reflect.jvm.internal.impl.types.L l2 = l0.getReturnType();
                        if(l2 == null) {
                            return false;
                        }
                        if(A.areEqual(((r)l0).getName(), B.EQUALS) && (TypeUtilsKt.isBoolean(l2) || TypeUtilsKt.isNothing(l2)) && l0.getValueParameters().size() == 1) {
                            kotlin.reflect.jvm.internal.impl.types.L l3 = ((j0)(((z0)l0.getValueParameters().get(0)))).getType();
                            A.checkNotNullExpressionValue(l3, "valueParameters[0].type");
                            return A.areEqual(TypeUtilsKt.replaceArgumentsWithStarProjections(l3), l1) && l0.getContextReceiverParameters().isEmpty() && l0.getExtensionReceiverParameter() == null;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final f resolveClassByFqName(U u0, d d0, b b0) {
        A.checkNotNullParameter(u0, "<this>");
        A.checkNotNullParameter(d0, "fqName");
        A.checkNotNullParameter(b0, "lookupLocation");
        if(d0.isRoot()) {
            return null;
        }
        d d1 = d0.parent();
        A.checkNotNullExpressionValue(d1, "fqName.parent()");
        o o0 = ((LazyPackageViewDescriptorImpl)u0.getPackage(d1)).getMemberScope();
        i i0 = d0.shortName();
        A.checkNotNullExpressionValue(i0, "fqName.shortName()");
        h h0 = o0.getContributedClassifier(i0, b0);
        f f0 = h0 instanceof f ? ((f)h0) : null;
        if(f0 != null) {
            return f0;
        }
        d d2 = d0.parent();
        A.checkNotNullExpressionValue(d2, "fqName.parent()");
        f f1 = s.resolveClassByFqName(u0, d2, b0);
        if(f1 != null) {
            o o1 = f1.getUnsubstitutedInnerClassesScope();
            if(o1 != null) {
                i i1 = d0.shortName();
                A.checkNotNullExpressionValue(i1, "fqName.shortName()");
                h h1 = o1.getContributedClassifier(i1, b0);
                return h1 instanceof f ? ((f)h1) : null;
            }
        }
        return null;
    }
}

