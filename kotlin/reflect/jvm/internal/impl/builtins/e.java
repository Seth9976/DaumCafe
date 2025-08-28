package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

public abstract class e {
    public static final boolean isMappedIntrinsicCompanionObject(d d0, f f0) {
        A.checkNotNullParameter(d0, "<this>");
        A.checkNotNullParameter(f0, "classDescriptor");
        if(kotlin.reflect.jvm.internal.impl.resolve.f.isCompanionObject(f0)) {
            c c0 = DescriptorUtilsKt.getClassId(f0);
            return s0.contains(d0.getClassIds(), (c0 == null ? null : c0.getOuterClassId()));
        }
        return false;
    }
}

