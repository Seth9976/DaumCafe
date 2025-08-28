package e;

import java.util.Iterator;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import t7.a;
import t7.m;

public final class b extends ContinuationImpl {
    public t7.b a;
    public Iterator b;
    public m c;
    public Object d;
    public int e;

    public b(d d0) {
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.d = object0;
        this.e |= 0x80000000;
        return a.a(null, null, this);
    }
}

