package kotlinx.coroutines;

import H8.c;
import U7.a;

public abstract class w0 {
    public static final p0 createEventLoop() {
        return new i(Thread.currentThread());
    }

    public static final boolean isIoDispatcherThread(Thread thread0) {
        return thread0 instanceof c ? ((c)thread0).isIo() : false;
    }

    public static final void platformAutoreleasePool(a a0) {
        a0.invoke();
    }

    public static final long processNextEventInCurrentThread() {
        p0 p00 = s1.INSTANCE.currentOrNull$kotlinx_coroutines_core();
        return p00 == null ? 0x7FFFFFFFFFFFFFFFL : p00.processNextEvent();
    }

    public static final long runSingleTaskFromCurrentSystemDispatcher() {
        Thread thread0 = Thread.currentThread();
        if(!(thread0 instanceof c)) {
            throw new IllegalStateException("Expected CoroutineScheduler.Worker, but got " + thread0);
        }
        return ((c)thread0).runSingleTask();
    }
}

