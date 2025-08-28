package kotlinx.coroutines.sync;

import kotlin.coroutines.d;
import kotlinx.coroutines.selects.i;

public interface b {
    i getOnLock();

    boolean holdsLock(Object arg1);

    boolean isLocked();

    Object lock(Object arg1, d arg2);

    boolean tryLock(Object arg1);

    void unlock(Object arg1);
}

