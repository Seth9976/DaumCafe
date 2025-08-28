package kotlinx.coroutines.rx2;

import kotlin.L;
import kotlin.coroutines.d;
import v7.C;

public final class i implements kotlinx.coroutines.flow.i {
    public final C b;

    public i(C c0) {
        super();
        this.b = c0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        this.b.onNext(object0);
        return L.INSTANCE;
    }
}

