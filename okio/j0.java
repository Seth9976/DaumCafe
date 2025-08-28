package okio;

import B.e;
import U7.a;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import kotlin.jvm.internal.A;

public class j0 {
    public static final i0 Companion;
    public static final j0 NONE;
    public boolean a;
    public long b;
    public long c;

    static {
        j0.Companion = new i0(null);
        j0.NONE = new h0();  // 初始化器: Lokio/j0;-><init>()V
    }

    public j0() {
        super();
    }

    public final void awaitSignal(Condition condition0) {
        A.checkNotNullParameter(condition0, "condition");
        try {
            boolean z = this.hasDeadline();
            long v = this.timeoutNanos();
            long v1 = 0L;
            if(!z && v == 0L) {
                condition0.await();
                return;
            }
            long v2 = System.nanoTime();
            if(z && v != 0L) {
                v = Math.min(v, this.deadlineNanoTime() - v2);
            }
            else if(z) {
                v = this.deadlineNanoTime() - v2;
            }
            if(v > 0L) {
                condition0.await(v, TimeUnit.NANOSECONDS);
                v1 = System.nanoTime() - v2;
            }
            if(v1 >= v) {
                throw new InterruptedIOException("timeout");
            }
        }
        catch(InterruptedException unused_ex) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }

    public j0 clearDeadline() {
        this.a = false;
        return this;
    }

    public j0 clearTimeout() {
        this.c = 0L;
        return this;
    }

    public final j0 deadline(long v, TimeUnit timeUnit0) {
        A.checkNotNullParameter(timeUnit0, "unit");
        if(v <= 0L) {
            throw new IllegalArgumentException(e.m(v, "duration <= 0: ").toString());
        }
        return this.deadlineNanoTime(timeUnit0.toNanos(v) + System.nanoTime());
    }

    public long deadlineNanoTime() {
        if(!this.a) {
            throw new IllegalStateException("No deadline");
        }
        return this.b;
    }

    public j0 deadlineNanoTime(long v) {
        this.a = true;
        this.b = v;
        return this;
    }

    public boolean hasDeadline() {
        return this.a;
    }

    public final Object intersectWith(j0 j00, a a0) {
        Object object1;
        Object object0;
        A.checkNotNullParameter(j00, "other");
        A.checkNotNullParameter(a0, "block");
        long v = this.timeoutNanos();
        long v1 = j00.timeoutNanos();
        long v2 = this.timeoutNanos();
        TimeUnit timeUnit0 = TimeUnit.NANOSECONDS;
        this.timeout(j0.Companion.minTimeout(v1, v2), timeUnit0);
        if(this.hasDeadline()) {
            long v3 = this.deadlineNanoTime();
            if(j00.hasDeadline()) {
                this.deadlineNanoTime(Math.min(this.deadlineNanoTime(), j00.deadlineNanoTime()));
            }
            try {
                object0 = a0.invoke();
            }
            catch(Throwable throwable0) {
                this.timeout(v, TimeUnit.NANOSECONDS);
                if(j00.hasDeadline()) {
                    this.deadlineNanoTime(v3);
                }
                throw throwable0;
            }
            this.timeout(v, timeUnit0);
            if(j00.hasDeadline()) {
                this.deadlineNanoTime(v3);
            }
            return object0;
        }
        if(j00.hasDeadline()) {
            this.deadlineNanoTime(j00.deadlineNanoTime());
        }
        try {
            object1 = a0.invoke();
        }
        catch(Throwable throwable1) {
            this.timeout(v, TimeUnit.NANOSECONDS);
            if(j00.hasDeadline()) {
                this.clearDeadline();
            }
            throw throwable1;
        }
        this.timeout(v, timeUnit0);
        if(j00.hasDeadline()) {
            this.clearDeadline();
        }
        return object1;
    }

    public void throwIfReached() {
        if(Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if(this.a && this.b - System.nanoTime() <= 0L) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public j0 timeout(long v, TimeUnit timeUnit0) {
        A.checkNotNullParameter(timeUnit0, "unit");
        if(v < 0L) {
            throw new IllegalArgumentException(e.m(v, "timeout < 0: ").toString());
        }
        this.c = timeUnit0.toNanos(v);
        return this;
    }

    public long timeoutNanos() {
        return this.c;
    }

    public final void waitUntilNotified(Object object0) {
        A.checkNotNullParameter(object0, "monitor");
        try {
            boolean z = this.hasDeadline();
            long v = this.timeoutNanos();
            long v1 = 0L;
            if(!z && v == 0L) {
                object0.wait();
                return;
            }
            long v2 = System.nanoTime();
            if(z && v != 0L) {
                v = Math.min(v, this.deadlineNanoTime() - v2);
            }
            else if(z) {
                v = this.deadlineNanoTime() - v2;
            }
            if(v > 0L) {
                object0.wait(v / 1000000L, ((int)(v - 1000000L * (v / 1000000L))));
                v1 = System.nanoTime() - v2;
            }
            if(v1 >= v) {
                throw new InterruptedIOException("timeout");
            }
        }
        catch(InterruptedException unused_ex) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }
}

