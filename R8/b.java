package r8;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.s;
import kotlin.reflect.jvm.internal.impl.descriptors.F;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.e;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.j0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.n;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public abstract class b {
    public static final boolean a(L l0) {
        h h0 = l0.getConstructor().getDeclarationDescriptor();
        v0 v00 = h0 instanceof v0 ? ((v0)h0) : null;
        if(v00 == null) {
            return false;
        }
        L l1 = TypeUtilsKt.getRepresentativeUpperBound(v00);
        return b.isInlineClassThatRequiresMangling(l1) || b.a(l1);
    }

    public static final boolean isInlineClassThatRequiresMangling(m m0) {
        A.checkNotNullParameter(m0, "<this>");
        return kotlin.reflect.jvm.internal.impl.resolve.h.isInlineClass(m0) && !A.areEqual(DescriptorUtilsKt.getFqNameSafe(((f)m0)), s.RESULT_FQ_NAME);
    }

    public static final boolean isInlineClassThatRequiresMangling(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        h h0 = l0.getConstructor().getDeclarationDescriptor();
        return h0 != null && b.isInlineClassThatRequiresMangling(h0);
    }

    public static final boolean shouldHideConstructorDueToInlineClassTypeValueParameters(c c0) {
        A.checkNotNullParameter(c0, "descriptor");
        e e0 = c0 instanceof e ? ((e)c0) : null;
        if(e0 == null) {
            return false;
        }
        if(F.isPrivate(((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)e0).getVisibility())) {
            return false;
        }
        f f0 = ((n)e0).getConstructedClass();
        A.checkNotNullExpressionValue(f0, "constructorDescriptor.constructedClass");
        if(kotlin.reflect.jvm.internal.impl.resolve.h.isInlineClass(f0)) {
            return false;
        }
        if(kotlin.reflect.jvm.internal.impl.resolve.f.isSealedClass(((n)e0).getConstructedClass())) {
            return false;
        }
        List list0 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)e0).getValueParameters();
        A.checkNotNullExpressionValue(list0, "constructorDescriptor.valueParameters");
        if(!(list0 instanceof Collection) || !list0.isEmpty()) {
            for(Object object0: list0) {
                L l0 = ((j0)(((z0)object0))).getType();
                A.checkNotNullExpressionValue(l0, "it.type");
                if(b.isInlineClassThatRequiresMangling(l0) || b.a(l0)) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }
}

