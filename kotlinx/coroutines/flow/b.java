package kotlinx.coroutines.flow;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.Ref.ObjectRef;

public final class B implements i {
    public final Ref.ObjectRef b;

    public B(Ref.ObjectRef ref$ObjectRef0) {
        super();
        this.b = ref$ObjectRef0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        this.b.element = object0;
        return L.INSTANCE;
    }
}

