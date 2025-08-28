package z1;

import U7.a;
import U7.l;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.A;

public final class c {
    public static final b Companion;
    public final ReentrantLock a;
    public final d b;
    public static final LinkedHashMap c;

    static {
        c.Companion = new b(null);
        c.c = new LinkedHashMap();
    }

    public c(String s, boolean z) {
        A.checkNotNullParameter(s, "filename");
        super();
        this.a = b.access$getThreadLock(c.Companion, s);
        this.b = z ? b.access$getFileLock(c.Companion, s) : null;
    }

    public static final Map access$getThreadLocksMap$cp() {
        return c.c;
    }

    public final Object withLock(a a0, l l0) {
        Object object0;
        A.checkNotNullParameter(a0, "onLocked");
        A.checkNotNullParameter(l0, "onLockError");
        ReentrantLock reentrantLock0 = this.a;
        reentrantLock0.lock();
        boolean z = false;
        d d0 = this.b;
        if(d0 != null) {
            try {
                d0.lock();
            }
            catch(Throwable throwable0) {
                goto label_19;
            }
        }
        try {
            z = true;
            object0 = a0.invoke();
            goto label_15;
        }
        catch(Throwable throwable1) {
            try {
                if(d0 != null) {
                    d0.unlock();
                }
                throw throwable1;
            label_15:
                if(d0 != null) {
                    d0.unlock();
                }
                goto label_26;
            }
            catch(Throwable throwable0) {
            }
        }
        try {
        label_19:
            if(z) {
                throw throwable0;
            }
            l0.invoke(throwable0);
            throw new KotlinNothingValueException();
        }
        catch(Throwable throwable2) {
        }
        reentrantLock0.unlock();
        throw throwable2;
    label_26:
        reentrantLock0.unlock();
        return object0;
    }
}

