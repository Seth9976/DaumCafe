package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.U;

public final class i {
    public final U a;
    public final boolean b;

    public i(U u0, boolean z) {
        A.checkNotNullParameter(u0, "ownerModuleDescriptor");
        super();
        this.a = u0;
        this.b = z;
    }

    public final U getOwnerModuleDescriptor() {
        return this.a;
    }

    public final boolean isAdditionalBuiltInsFeatureSupported() {
        return this.b;
    }
}

