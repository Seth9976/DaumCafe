package X7;

import U7.q;
import kotlin.jvm.internal.A;
import kotlin.reflect.z;

public final class a extends e {
    public final q b;

    public a(Object object0, q q0) {
        this.b = q0;
        super(object0);
    }

    @Override  // X7.e
    public final void afterChange(z z0, Object object0, Object object1) {
        A.checkNotNullParameter(z0, "property");
        this.b.invoke(z0, object0, object1);
    }
}

