package androidx.room;

import U7.l;
import U7.p;
import kotlin.coroutines.d;

public interface t0 extends G {
    Object rollback(Object arg1, d arg2);

    @Override  // androidx.room.G
    Object usePrepared(String arg1, l arg2, d arg3);

    Object withNestedTransaction(p arg1, d arg2);
}

