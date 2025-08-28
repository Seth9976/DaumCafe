package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.j0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.load.kotlin.E;
import kotlin.reflect.jvm.internal.impl.load.kotlin.F;
import kotlin.reflect.jvm.internal.impl.load.kotlin.Z;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class v {
    public v(s s0) {
        super();
    }

    public static F a(L l0, z0 z00) {
        if(!Z.forceSingleValueParameterBoxing(l0)) {
            if(l0.getValueParameters().size() != 1) {
                goto label_12;
            }
            m m0 = l0.getContainingDeclaration();
            f f0 = null;
            f f1 = m0 instanceof f ? ((f)m0) : null;
            if(f1 == null) {
                goto label_12;
            }
            List list0 = l0.getValueParameters();
            A.checkNotNullExpressionValue(list0, "f.valueParameters");
            h h0 = ((j0)(((z0)s0.single(list0)))).getType().getConstructor().getDeclarationDescriptor();
            if(h0 instanceof f) {
                f0 = (f)h0;
            }
            if(f0 == null || !n.isPrimitiveClass(f1) || !A.areEqual(DescriptorUtilsKt.getFqNameSafe(f1), DescriptorUtilsKt.getFqNameSafe(f0))) {
            label_12:
                kotlin.reflect.jvm.internal.impl.types.L l1 = ((j0)z00).getType();
                A.checkNotNullExpressionValue(l1, "valueParameterDescriptor.type");
                return Z.mapToJvmType(l1);
            }
        }
        kotlin.reflect.jvm.internal.impl.types.L l2 = ((j0)z00).getType();
        A.checkNotNullExpressionValue(l2, "valueParameterDescriptor.type");
        return Z.mapToJvmType(TypeUtilsKt.makeNullable(l2));
    }

    public final boolean doesJavaOverrideHaveIncompatibleValueParameterKinds(b b0, b b1) {
        A.checkNotNullParameter(b0, "superDescriptor");
        A.checkNotNullParameter(b1, "subDescriptor");
        if(b1 instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.f && b0 instanceof L) {
            ((kotlin.reflect.jvm.internal.impl.load.java.descriptors.f)b1).getValueParameters().size();
            ((L)b0).getValueParameters().size();
            List list0 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)((kotlin.reflect.jvm.internal.impl.load.java.descriptors.f)b1).getOriginal()).getValueParameters();
            A.checkNotNullExpressionValue(list0, "subDescriptor.original.valueParameters");
            List list1 = ((L)b0).getOriginal().getValueParameters();
            A.checkNotNullExpressionValue(list1, "superDescriptor.original.valueParameters");
            for(Object object0: s0.zip(list0, list1)) {
                z0 z00 = (z0)((Pair)object0).component1();
                z0 z01 = (z0)((Pair)object0).component2();
                A.checkNotNullExpressionValue(z00, "subParameter");
                F f0 = v.a(((L)b1), z00);
                A.checkNotNullExpressionValue(z01, "superParameter");
                if(f0 instanceof E != v.a(((L)b0), z01) instanceof E) {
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

