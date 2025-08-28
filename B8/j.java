package b8;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.collections.x0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.F;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public final class j {
    public j(s s0) {
        super();
    }

    public final k create(e e0, boolean z) {
        String s1;
        A.checkNotNullParameter(e0, "functionClass");
        List list0 = e0.getDeclaredTypeParameters();
        k k0 = new k(e0, null, CallableMemberDescriptor.Kind.DECLARATION, z, null);
        k0 k00 = e0.getThisAsReceiverParameter();
        List list1 = h0.emptyList();
        List list2 = h0.emptyList();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            if(((v0)object0).getVariance() != Variance.IN_VARIANCE) {
                break;
            }
            arrayList0.add(object0);
        }
        Iterable iterable0 = s0.withIndex(arrayList0);
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object1: iterable0) {
            int v = ((x0)object1).getIndex();
            v0 v00 = (v0)((x0)object1).getValue();
            k.Factory.getClass();
            String s = v00.getName().asString();
            A.checkNotNullExpressionValue(s, "typeParameter.name.asString()");
            if(A.areEqual(s, "T")) {
                s1 = "instance";
            }
            else if(A.areEqual(s, "E")) {
                s1 = "receiver";
            }
            else {
                s1 = s.toLowerCase(Locale.ROOT);
                A.checkNotNullExpressionValue(s1, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            }
            i i0 = i.identifier(s1);
            A.checkNotNullExpressionValue(i0, "identifier(name)");
            T t0 = v00.getDefaultType();
            A.checkNotNullExpressionValue(t0, "typeParameter.defaultType");
            A.checkNotNullExpressionValue(o0.NO_SOURCE, "NO_SOURCE");
            arrayList1.add(new kotlin.reflect.jvm.internal.impl.descriptors.impl.i0(k0, null, v, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY(), i0, t0, false, false, false, null, o0.NO_SOURCE));
        }
        k0.initialize(null, k00, list1, list2, arrayList1, ((v0)s0.last(list0)).getDefaultType(), Modality.ABSTRACT, F.PUBLIC);
        k0.setHasSynthesizedParameterNames(true);
        return k0;
    }
}

