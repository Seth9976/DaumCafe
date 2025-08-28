package kotlinx.coroutines.internal;

import U7.a;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.locks.ReentrantLock;

public abstract class e {
    public static final Method a;

    static {
        Method method0 = null;
        try {
            method0 = ScheduledThreadPoolExecutor.class.getMethod("setRemoveOnCancelPolicy", Boolean.TYPE);
        }
        catch(Throwable unused_ex) {
        }
        e.a = method0;
    }

    public static void ReentrantLock$annotations() {
    }

    public static void WorkaroundAtomicReference$annotations() {
    }

    public static final Set identitySet(int v) {
        return Collections.newSetFromMap(new IdentityHashMap(v));
    }

    public static final boolean removeFutureOnCancel(Executor executor0) {
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor0 = executor0 instanceof ScheduledThreadPoolExecutor ? ((ScheduledThreadPoolExecutor)executor0) : null;
            if(scheduledThreadPoolExecutor0 == null) {
                return false;
            }
            Method method0 = e.a;
            if(method0 == null) {
                return false;
            }
            method0.invoke(scheduledThreadPoolExecutor0, Boolean.TRUE);
            return true;
        }
        catch(Throwable unused_ex) {
            return false;
        }
    }

    public static final Object withLock(ReentrantLock reentrantLock0, a a0) {
        Object object0;
        reentrantLock0.lock();
        try {
            object0 = a0.invoke();
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
        return object0;
    }
}

