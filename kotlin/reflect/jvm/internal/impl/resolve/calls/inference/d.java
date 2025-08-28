package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.K0;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.t;

public final class d extends t {
    public final boolean b;

    public d(K0 k00, boolean z) {
        this.b = z;
        super(k00);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.t
    public boolean approximateContravariantCapturedTypes() {
        return this.b;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.t
    public E0 get(L l0) {
        A.checkNotNullParameter(l0, "key");
        E0 e00 = super.get(l0);
        E0 e01 = null;
        if(e00 != null) {
            h h0 = l0.getConstructor().getDeclarationDescriptor();
            if(h0 instanceof v0) {
                e01 = (v0)h0;
            }
            return e.access$createCapturedIfNeeded(e00, ((v0)e01));
        }
        return null;
    }
}

