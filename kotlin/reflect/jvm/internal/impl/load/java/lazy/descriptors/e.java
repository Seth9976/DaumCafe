package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.Comparator;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

public final class e implements Comparator {
    public e() {
        super();
    }

    @Override
    public final int compare(Object object0, Object object1) {
        return M7.e.compareValues(DescriptorUtilsKt.getFqNameSafe(((f)object0)).asString(), DescriptorUtilsKt.getFqNameSafe(((f)object1)).asString());
    }
}

