package kotlin.reflect.jvm.internal.impl.descriptors;

import com.google.common.base.z;
import kotlin.jvm.internal.A;

public abstract class N {
    public static final S a;

    static {
        N.a = new S("InvalidModuleNotifier");
    }

    public static final void moduleInvalidated(U u0) {
        A.checkNotNullParameter(u0, "<this>");
        z.y(u0.getCapability(N.a));
        throw new InvalidModuleException("Accessing invalid module descriptor " + u0);
    }
}

