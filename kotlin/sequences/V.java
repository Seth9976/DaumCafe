package kotlin.sequences;

import java.util.Collection;
import java.util.Iterator;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;

public abstract class v {
    public v() {
        super();
    }

    public abstract Object yield(Object arg1, d arg2);

    public final Object yieldAll(Iterable iterable0, d d0) {
        if(iterable0 instanceof Collection && ((Collection)iterable0).isEmpty()) {
            return L.INSTANCE;
        }
        Object object0 = this.yieldAll(iterable0.iterator(), d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public abstract Object yieldAll(Iterator arg1, d arg2);

    public final Object yieldAll(t t0, d d0) {
        Object object0 = this.yieldAll(t0.iterator(), d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

