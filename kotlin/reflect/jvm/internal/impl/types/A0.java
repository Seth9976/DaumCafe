package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.i;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

public abstract class a0 {
    public static final L a(ArrayList arrayList0, List list0, n n0) {
        L l0 = O0.create(new Z(arrayList0)).substitute(((L)s0.first(list0)), Variance.OUT_VARIANCE);
        if(l0 == null) {
            l0 = n0.getDefaultBound();
        }
        A.checkNotNullExpressionValue(l0, "typeParameters: List<Typ… ?: builtIns.defaultBound");
        return l0;
    }

    public static final L starProjectionType(v0 v00) {
        A.checkNotNullParameter(v00, "<this>");
        m m0 = v00.getContainingDeclaration();
        A.checkNotNullExpressionValue(m0, "this.containingDeclaration");
        if(m0 instanceof i) {
            List list0 = ((i)m0).getTypeConstructor().getParameters();
            A.checkNotNullExpressionValue(list0, "descriptor.typeConstructor.parameters");
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
            for(Object object0: list0) {
                x0 x00 = ((v0)object0).getTypeConstructor();
                A.checkNotNullExpressionValue(x00, "it.typeConstructor");
                arrayList0.add(x00);
            }
            List list1 = v00.getUpperBounds();
            A.checkNotNullExpressionValue(list1, "upperBounds");
            return a0.a(arrayList0, list1, DescriptorUtilsKt.getBuiltIns(v00));
        }
        if(!(m0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.L)) {
            throw new IllegalArgumentException("Unsupported descriptor type to build star projection type based on type parameters of it");
        }
        List list2 = ((kotlin.reflect.jvm.internal.impl.descriptors.L)m0).getTypeParameters();
        A.checkNotNullExpressionValue(list2, "descriptor.typeParameters");
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(list2, 10));
        for(Object object1: list2) {
            x0 x01 = ((v0)object1).getTypeConstructor();
            A.checkNotNullExpressionValue(x01, "it.typeConstructor");
            arrayList1.add(x01);
        }
        List list3 = v00.getUpperBounds();
        A.checkNotNullExpressionValue(list3, "upperBounds");
        return a0.a(arrayList1, list3, DescriptorUtilsKt.getBuiltIns(v00));
    }
}

