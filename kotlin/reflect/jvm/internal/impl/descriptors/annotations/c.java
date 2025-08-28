package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import v8.i;

public abstract class c {
    public static d getFqName(kotlin.reflect.jvm.internal.impl.descriptors.annotations.d d0) {
        f f0 = DescriptorUtilsKt.getAnnotationClass(d0);
        if(f0 != null) {
            if(i.isError(f0)) {
                f0 = null;
            }
            return f0 == null ? null : DescriptorUtilsKt.fqNameOrNull(f0);
        }
        return null;
    }
}

