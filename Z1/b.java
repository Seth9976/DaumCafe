package z1;

import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.s;

public final class b {
    public b(s s0) {
        super();
    }

    public static final d access$getFileLock(b b0, String s) {
        b0.getClass();
        return new d(s);
    }

    public static final ReentrantLock access$getThreadLock(b b0, String s) {
        ReentrantLock reentrantLock0;
        __monitor_enter(b0);
        try {
            Map map0 = c.access$getThreadLocksMap$cp();
            Object object0 = map0.get(s);
            if(object0 == null) {
                object0 = new ReentrantLock();
                map0.put(s, object0);
            }
            reentrantLock0 = (ReentrantLock)object0;
        }
        catch(Throwable throwable0) {
            __monitor_exit(b0);
            throw throwable0;
        }
        __monitor_exit(b0);
        return reentrantLock0;
    }
}

