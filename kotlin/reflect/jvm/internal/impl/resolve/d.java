package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collections;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.n;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;

public final class d extends n {
    public d(f f0, o0 o00, boolean z) {
        if(f0 != null) {
            if(o00 != null) {
                super(f0, null, i.Companion.getEMPTY(), true, CallableMemberDescriptor.Kind.DECLARATION, o00);
                this.initialize(Collections.emptyList(), kotlin.reflect.jvm.internal.impl.resolve.f.getDefaultConstructorVisibility(f0, z));
                return;
            }
            d.a(1);
            throw null;
        }
        d.a(0);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.n
    public static void a(int v) {
        Object[] arr_object = new Object[3];
        arr_object[0] = v == 1 ? "source" : "containingClass";
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory$DefaultClassConstructorDescriptor";
        arr_object[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }
}

