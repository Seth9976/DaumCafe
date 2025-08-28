package kotlin.reflect.jvm.internal.impl.descriptors;

import t8.h;

public final class B extends r {
    public static void a(int v) {
        Object[] arr_object = new Object[3];
        arr_object[0] = v == 1 ? "from" : "what";
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6";
        arr_object[2] = "isVisible";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.G
    public boolean isVisible(h h0, q q0, m m0, boolean z) {
        if(q0 != null) {
            if(m0 != null) {
                throw new IllegalStateException("This method shouldn\'t be invoked for LOCAL visibility");
            }
            B.a(1);
            throw null;
        }
        B.a(0);
        throw null;
    }
}

