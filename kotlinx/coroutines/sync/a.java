package kotlinx.coroutines.sync;

import kotlin.coroutines.d;
import kotlin.f;

public abstract class a {
    @f
    public static void getOnLock$annotations() {
    }

    public static Object lock$default(b b0, Object object0, d d0, int v, Object object1) {
        if(object1 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lock");
        }
        if((v & 1) != 0) {
            object0 = null;
        }
        return b0.lock(object0, d0);
    }

    public static boolean tryLock$default(b b0, Object object0, int v, Object object1) {
        if(object1 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryLock");
        }
        if((v & 1) != 0) {
            object0 = null;
        }
        return b0.tryLock(object0);
    }

    public static void unlock$default(b b0, Object object0, int v, Object object1) {
        if(object1 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unlock");
        }
        if((v & 1) != 0) {
            object0 = null;
        }
        b0.unlock(object0);
    }
}

