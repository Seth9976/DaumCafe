package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.reflect.jvm.internal.impl.resolve.f;
import kotlin.reflect.jvm.internal.impl.util.u;
import t8.h;

public final class z extends r {
    public static void a(int v) {
        Object[] arr_object = new Object[3];
        arr_object[0] = v == 1 ? "from" : "what";
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4";
        arr_object[2] = "isVisible";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.G
    public boolean isVisible(h h0, q q0, m m0, boolean z) {
        if(q0 != null) {
            if(m0 != null) {
                U u0 = f.getContainingModule(q0);
                return f.getContainingModule(m0).shouldSeeInternalsOf(u0) ? ((u)F.b).isInFriendModule(q0, m0) : false;
            }
            z.a(1);
            throw null;
        }
        z.a(0);
        throw null;
    }
}

