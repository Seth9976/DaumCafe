package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.f0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.F;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.P;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.g0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.u;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.m0;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.x0;
import v8.i;

public abstract class t {
    public static final P a;

    static {
        u u0 = new u(i.INSTANCE.getErrorModule(), s.COROUTINES_PACKAGE_FQ_NAME);
        kotlin.reflect.jvm.internal.impl.name.i i0 = s.CONTINUATION_INTERFACE_FQ_NAME.shortName();
        P p0 = new P(u0, ClassKind.INTERFACE, false, false, i0, o0.NO_SOURCE, v.NO_LOCKS);
        p0.setModality(Modality.ABSTRACT);
        p0.setVisibility(F.PUBLIC);
        kotlin.reflect.jvm.internal.impl.name.i i1 = kotlin.reflect.jvm.internal.impl.name.i.identifier("T");
        p0.setTypeParameterDescriptors(f0.listOf(g0.createWithDefaultBound(p0, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY(), false, Variance.IN_VARIANCE, i1, 0, v.NO_LOCKS)));
        p0.createTypeConstructor();
        t.a = p0;
    }

    public static final T transformSuspendFunctionToRuntimeFunctionType(L l0) {
        A.checkNotNullParameter(l0, "suspendFunType");
        h.isSuspendFunctionType(l0);
        n n0 = TypeUtilsKt.getBuiltIns(l0);
        kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i0 = l0.getAnnotations();
        L l1 = h.getReceiverTypeFromFunctionType(l0);
        List list0 = h.getContextReceiverTypesFromFunctionType(l0);
        Iterable iterable0 = h.getValueParameterTypesFromFunctionType(l0);
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(((E0)object0).getType());
        }
        m0 m00 = m0.Companion.getEmpty();
        x0 x00 = t.a.getTypeConstructor();
        A.checkNotNullExpressionValue(x00, "FAKE_CONTINUATION_CLASS_DESCRIPTOR.typeConstructor");
        List list1 = s0.plus(arrayList0, KotlinTypeFactory.simpleType$default(m00, x00, f0.listOf(TypeUtilsKt.asTypeProjection(h.getReturnTypeFromFunctionType(l0))), false, null, 16, null));
        T t0 = TypeUtilsKt.getBuiltIns(l0).getNullableAnyType();
        A.checkNotNullExpressionValue(t0, "suspendFunType.builtIns.nullableAnyType");
        return h.createFunctionType$default(n0, i0, l1, list0, list1, null, t0, false, 0x80, null).makeNullableAsSpecified(l0.isMarkedNullable());
    }
}

