package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.reflect.jvm.internal.impl.resolve.f;
import t8.e;
import t8.h;
import t8.i;

public final class x extends r {
    public static void a(int v) {
        Object[] arr_object = new Object[3];
        arr_object[0] = v == 1 ? "from" : "what";
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2";
        arr_object[2] = "isVisible";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.G
    public boolean isVisible(h h0, q q0, m m0, boolean z) {
        if(q0 != null) {
            if(m0 != null) {
                if(F.PRIVATE.isVisible(h0, q0, m0, z)) {
                    if(h0 == F.ALWAYS_SUITABLE_RECEIVER) {
                        return true;
                    }
                    if(h0 == F.a) {
                        return false;
                    }
                    m m1 = f.getParentOfType(q0, kotlin.reflect.jvm.internal.impl.descriptors.f.class);
                    return m1 == null || !(h0 instanceof i) ? false : ((e)(((i)h0))).getClassDescriptor().getOriginal().equals(m1.getOriginal());
                }
                return false;
            }
            x.a(1);
            throw null;
        }
        x.a(0);
        throw null;
    }
}

