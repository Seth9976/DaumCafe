package kotlinx.coroutines.flow;

import U7.a;
import kotlin.L;
import kotlin.coroutines.d;

public final class k implements h {
    public final a b;

    public k(a a0) {
        this.b = a0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        Object object0 = i0.emit(this.b.invoke(), d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

