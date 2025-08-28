package kotlinx.coroutines.flow;

import kotlin.coroutines.d;

public final class h0 implements i {
    public final Throwable e;

    public h0(Throwable throwable0) {
        super();
        this.e = throwable0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        throw this.e;
    }
}

