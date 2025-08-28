package kotlinx.coroutines.flow.internal;

import U7.q;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class j implements h {
    public final h b;
    public final h c;
    public final q d;

    public j(h h0, h h1, q q0) {
        this.b = h0;
        this.c = h1;
        this.d = q0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        Object object0 = W.coroutineScope(new kotlinx.coroutines.flow.internal.CombineKt.zipImpl.1.1(this.b, this.c, i0, this.d, null), d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

