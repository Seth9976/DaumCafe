package coil.size;

import kotlin.coroutines.d;
import kotlin.jvm.internal.A;

public final class g implements k {
    public final j b;

    public g(j j0) {
        super();
        this.b = j0;
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof g && A.areEqual(this.b, ((g)object0).b);
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }

    @Override  // coil.size.k
    public Object size(d d0) {
        return this.b;
    }
}

