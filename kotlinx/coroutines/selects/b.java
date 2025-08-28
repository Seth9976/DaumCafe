package kotlinx.coroutines.selects;

import U7.l;
import kotlinx.coroutines.DelayKt;

public abstract class b {
    public static final void onTimeout(d d0, long v, l l0) {
        d0.invoke(new OnTimeout(v).getSelectClause(), l0);
    }

    public static final void onTimeout-8Mi8wO0(d d0, long v, l l0) {
        b.onTimeout(d0, DelayKt.toDelayMillis-LRDsOJo(v), l0);
    }
}

