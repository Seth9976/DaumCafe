package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.s;

public final class P {
    public P(s s0) {
        super();
    }

    public final Modality convertFromFlags(boolean z, boolean z1, boolean z2) {
        if(z) {
            return Modality.SEALED;
        }
        if(z1) {
            return Modality.ABSTRACT;
        }
        return z2 ? Modality.OPEN : Modality.FINAL;
    }
}

