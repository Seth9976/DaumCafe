package kotlinx.coroutines.internal;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.P;

public final class r implements Runnable {
    public Runnable b;
    public final s c;

    public r(s s0, Runnable runnable0) {
        this.c = s0;
        super();
        this.b = runnable0;
    }

    @Override
    public void run() {
        s s0;
        int v = 0;
        do {
            try {
                this.b.run();
            }
            catch(Throwable throwable0) {
                P.handleCoroutineException(EmptyCoroutineContext.INSTANCE, throwable0);
            }
            s0 = this.c;
            Runnable runnable0 = s.access$obtainTaskOrDeallocateWorker(s0);
            if(runnable0 == null) {
                return;
            }
            this.b = runnable0;
            ++v;
        }
        while(v < 16 || !s.access$getDispatcher$p(s0).isDispatchNeeded(s0));
        s.access$getDispatcher$p(s0).dispatch(s0, this);
    }
}

