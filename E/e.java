package e;

import java.util.Collection;
import java.util.Iterator;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import t7.a;
import t7.b;
import t7.m;

public final class e extends ContinuationImpl {
    public b a;
    public Collection b;
    public Iterator c;
    public m d;
    public Collection e;
    public Object f;
    public int g;

    public e(d d0) {
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.f = object0;
        this.g |= 0x80000000;
        return a.d(null, null, this);
    }
}

