package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.G0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.types.A0;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.z0;

public abstract class s {
    public static final A0 createMappedTypeParametersSubstitution(f f0, f f1) {
        A.checkNotNullParameter(f0, "from");
        A.checkNotNullParameter(f1, "to");
        f0.getDeclaredTypeParameters().size();
        f1.getDeclaredTypeParameters().size();
        z0 z00 = A0.Companion;
        List list0 = f0.getDeclaredTypeParameters();
        A.checkNotNullExpressionValue(list0, "from.declaredTypeParameters");
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            arrayList0.add(((v0)object0).getTypeConstructor());
        }
        List list1 = f1.getDeclaredTypeParameters();
        A.checkNotNullExpressionValue(list1, "to.declaredTypeParameters");
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(list1, 10));
        for(Object object1: list1) {
            T t0 = ((v0)object1).getDefaultType();
            A.checkNotNullExpressionValue(t0, "it.defaultType");
            arrayList1.add(TypeUtilsKt.asTypeProjection(t0));
        }
        return z0.createByConstructorsMap$default(z00, G0.toMap(s0.zip(arrayList0, arrayList1)), false, 2, null);
    }
}

