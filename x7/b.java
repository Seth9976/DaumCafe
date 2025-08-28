package X7;

import U7.q;
import kotlin.jvm.internal.A;
import kotlin.reflect.z;

public final class b extends e {
    public final q b;

    public b(Object object0, q q0) {
        this.b = q0;
        super(object0);
    }

    @Override  // X7.e
    public final boolean beforeChange(z z0, Object object0, Object object1) {
        A.checkNotNullParameter(z0, "property");
        return ((Boolean)this.b.invoke(z0, object0, object1)).booleanValue();
    }
}

