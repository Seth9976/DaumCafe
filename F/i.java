package f;

import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import u7.b;

public final class i extends ContinuationImpl {
    public b a;
    public Object b;
    public final b c;
    public int d;

    public i(b b0, d d0) {
        this.c = b0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.b = object0;
        this.d |= 0x80000000;
        return this.c.a(null, this);
    }
}

