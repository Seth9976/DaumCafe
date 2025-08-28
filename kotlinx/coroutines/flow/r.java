package kotlinx.coroutines.flow;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.Ref.IntRef;

public final class r implements i {
    public final Ref.IntRef b;

    public r(Ref.IntRef ref$IntRef0) {
        super();
        this.b = ref$IntRef0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        ++this.b.element;
        return L.INSTANCE;
    }
}

