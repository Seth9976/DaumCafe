package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.f;

public final class h extends k {
    public final f a;

    public h(f f0) {
        A.checkNotNullParameter(f0, "descriptor");
        super(null);
        this.a = f0;
    }

    public final f getDescriptor() {
        return this.a;
    }
}

