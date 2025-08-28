package kotlinx.serialization.internal;

import kotlin.jvm.internal.A;
import kotlinx.serialization.descriptors.r;

public final class e extends a0 {
    public e(r r0) {
        A.checkNotNullParameter(r0, "elementDesc");
        super(r0, null);
    }

    @Override  // kotlinx.serialization.internal.a0
    public String getSerialName() {
        return "kotlin.collections.ArrayList";
    }
}

