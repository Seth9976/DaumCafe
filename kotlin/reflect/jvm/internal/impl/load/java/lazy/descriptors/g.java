package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.i;

public final class g {
    public final i a;
    public final i8.g b;

    public g(i i0, i8.g g0) {
        A.checkNotNullParameter(i0, "name");
        super();
        this.a = i0;
        this.b = g0;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof g && A.areEqual(this.a, ((g)object0).a);
    }

    public final i8.g getJavaClass() {
        return this.b;
    }

    public final i getName() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }
}

