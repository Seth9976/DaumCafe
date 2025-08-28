package androidx.room;

import Bd.e;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.A;

public final class s0 implements Executor {
    public final Executor b;
    public final ArrayDeque c;
    public Runnable d;
    public final Object e;

    public s0(Executor executor0) {
        A.checkNotNullParameter(executor0, "executor");
        super();
        this.b = executor0;
        this.c = new ArrayDeque();
        this.e = new Object();
    }

    @Override
    public void execute(Runnable runnable0) {
        A.checkNotNullParameter(runnable0, "command");
        Object object0 = this.e;
        __monitor_enter(object0);
        try {
            e e0 = new e(16, runnable0, this);
            this.c.offer(e0);
            if(this.d == null) {
                this.scheduleNext();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public final void scheduleNext() {
        Object object0 = this.e;
        __monitor_enter(object0);
        try {
            Object object1 = this.c.poll();
            this.d = (Runnable)object1;
            if(object1 != null) {
                this.b.execute(((Runnable)object1));
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }
}

