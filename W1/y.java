package W1;

import X1.a;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

public final class y implements a {
    public final ArrayDeque b;
    public final Executor c;
    public Runnable d;
    public final Object e;

    public y(Executor executor0) {
        super();
        this.c = executor0;
        this.b = new ArrayDeque();
        this.e = new Object();
    }

    public final void a() {
        Runnable runnable0 = (Runnable)this.b.poll();
        this.d = runnable0;
        if(runnable0 != null) {
            this.c.execute(runnable0);
        }
    }

    @Override
    public void execute(Runnable runnable0) {
        Object object0 = this.e;
        __monitor_enter(object0);
        try {
            x x0 = new x(this, runnable0);
            this.b.add(x0);
            if(this.d == null) {
                this.a();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public Executor getDelegatedExecutor() {
        return this.c;
    }

    @Override  // X1.a
    public boolean hasPendingTasks() {
        __monitor_enter(this.e);
        __monitor_exit(this.e);
        return !this.b.isEmpty();
    }
}

