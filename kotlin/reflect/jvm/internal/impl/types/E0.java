package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.G0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;

public final class e0 {
    public e0(s s0) {
        super();
    }

    public final f0 create(f0 f00, u0 u00, List list0) {
        A.checkNotNullParameter(u00, "typeAliasDescriptor");
        A.checkNotNullParameter(list0, "arguments");
        List list1 = ((AbstractTypeAliasDescriptor)u00).getTypeConstructor().getParameters();
        A.checkNotNullExpressionValue(list1, "typeAliasDescriptor.typeConstructor.parameters");
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list1, 10));
        for(Object object0: list1) {
            arrayList0.add(((v0)object0).getOriginal());
        }
        return new f0(f00, ((AbstractTypeAliasDescriptor)u00), list0, G0.toMap(s0.zip(arrayList0, list0)), null);
    }
}

