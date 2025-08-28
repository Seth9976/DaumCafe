package e;

import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import t7.n;

public final class t extends ContinuationImpl {
    public n a;
    public Object b;
    public final n c;
    public int d;

    public t(n n0, d d0) {
        this.c = n0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.b = object0;
        this.d |= 0x80000000;
        return this.c.b(null, this);
    }
}

