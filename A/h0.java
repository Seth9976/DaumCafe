package a;

import d.i;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

public final class h0 extends ContinuationImpl {
    public Object a;
    public int b;
    public final i c;

    public h0(i i0, d d0) {
        this.c = i0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.a = object0;
        this.b |= 0x80000000;
        return this.c.emit(null, this);
    }
}

