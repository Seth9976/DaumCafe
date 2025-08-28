package kotlin.reflect.full;

import kotlin.jvm.internal.A;
import kotlin.reflect.d;
import kotlin.reflect.jvm.internal.impl.utils.e;
import kotlin.reflect.w;

public final class b implements e {
    public final w a;

    public b(w w0) {
        super();
        this.a = w0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.utils.e
    public Iterable getNeighbors(Object object0) {
        A.checkNotNullParameter(this.a, "$tmp0");
        return (Iterable)this.a.invoke(((d)object0));
    }
}

