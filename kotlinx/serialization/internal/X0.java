package kotlinx.serialization.internal;

import kotlin.jvm.internal.A;
import kotlinx.serialization.descriptors.r;

public final class x0 extends a0 {
    public final String b;

    public x0(r r0) {
        A.checkNotNullParameter(r0, "primitive");
        super(r0, null);
        this.b = r0.getSerialName() + "Array";
    }

    @Override  // kotlinx.serialization.internal.a0
    public String getSerialName() {
        return this.b;
    }
}

