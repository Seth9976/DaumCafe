package a;

import d.f;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

public final class d extends ContinuationImpl {
    public Object a;
    public int b;
    public final f c;

    public d(f f0, kotlin.coroutines.d d0) {
        this.c = f0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.a = object0;
        this.b |= 0x80000000;
        return this.c.emit(null, this);
    }
}

