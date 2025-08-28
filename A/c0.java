package a;

import d.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

public final class c0 extends ContinuationImpl {
    public Object a;
    public int b;
    public final d c;

    public c0(d d0, kotlin.coroutines.d d1) {
        this.c = d0;
        super(d1);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.a = object0;
        this.b |= 0x80000000;
        return this.c.emit(null, this);
    }
}

