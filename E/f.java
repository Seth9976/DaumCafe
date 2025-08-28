package e;

import java.util.Iterator;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import t7.a;
import t7.b;

public final class f extends ContinuationImpl {
    public b a;
    public Iterator b;
    public Object c;
    public int d;

    public f(d d0) {
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.c = object0;
        this.d |= 0x80000000;
        return a.e(null, null, this);
    }
}

