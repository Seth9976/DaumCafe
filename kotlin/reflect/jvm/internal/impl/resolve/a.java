package kotlin.reflect.jvm.internal.impl.resolve;

import M7.e;
import java.util.Comparator;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

public final class a implements Comparator {
    public a() {
        super();
    }

    @Override
    public final int compare(Object object0, Object object1) {
        return e.compareValues(DescriptorUtilsKt.getFqNameSafe(((f)object0)).asString(), DescriptorUtilsKt.getFqNameSafe(((f)object1)).asString());
    }
}

