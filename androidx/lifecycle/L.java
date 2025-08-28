package androidx.lifecycle;

import Bd.e;
import java.util.ArrayDeque;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.c1;
import kotlinx.coroutines.j0;

public final class l {
    public boolean a;
    public boolean b;
    public boolean c;
    public final ArrayDeque d;

    public l() {
        super();
        this.a = true;
        this.d = new ArrayDeque();
    }

    // 去混淆评级： 低(20)
    public final boolean canRun() {
        return this.b || !this.a;
    }

    public final void dispatchAndEnqueue(m m0, Runnable runnable0) {
        A.checkNotNullParameter(m0, "context");
        A.checkNotNullParameter(runnable0, "runnable");
        c1 c10 = j0.getMain().getImmediate();
        if(!c10.isDispatchNeeded(m0) && !this.canRun()) {
            if(!this.d.offer(runnable0)) {
                throw new IllegalStateException("cannot enqueue any more runnables");
            }
            this.drainQueue();
            return;
        }
        c10.dispatch(m0, new e(15, this, runnable0));
    }

    public final void drainQueue() {
        if(this.c) {
            return;
        }
        try {
            this.c = true;
            while(true) {
                ArrayDeque arrayDeque0 = this.d;
                if(arrayDeque0.isEmpty() || !this.canRun()) {
                    break;
                }
                Runnable runnable0 = (Runnable)arrayDeque0.poll();
                if(runnable0 != null) {
                    runnable0.run();
                }
            }
            this.c = false;
        }
        catch(Throwable throwable0) {
            this.c = false;
            throw throwable0;
        }
    }

    public final void finish() {
        this.b = true;
        this.drainQueue();
    }

    public final void pause() {
        this.a = true;
    }

    public final void resume() {
        if(!this.a) {
            return;
        }
        if(this.b) {
            throw new IllegalStateException("Cannot resume a finished dispatcher");
        }
        this.a = false;
        this.drainQueue();
    }
}

