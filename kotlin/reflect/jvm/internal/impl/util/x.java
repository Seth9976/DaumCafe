package kotlin.reflect.jvm.internal.impl.util;

import X7.f;
import kotlin.jvm.internal.A;
import kotlin.reflect.d;
import kotlin.reflect.z;

public final class x extends a implements f {
    public x(d d0, int v) {
        A.checkNotNullParameter(d0, "key");
        super(d0, v);
    }

    @Override  // X7.f
    public Object getValue(Object object0, z z0) {
        return this.getValue(((b)object0), z0);
    }

    public Object getValue(b b0, z z0) {
        A.checkNotNullParameter(b0, "thisRef");
        A.checkNotNullParameter(z0, "property");
        A.checkNotNullParameter(b0, "thisRef");
        return b0.a().get(this.a);
    }
}

