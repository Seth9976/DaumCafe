package app.cash.molecule;

import android.view.Choreographer.FrameCallback;

public final class b implements Choreographer.FrameCallback, Runnable {
    public final c b;

    public b(c c0) {
        super();
        this.b = c0;
    }

    @Override  // android.view.Choreographer$FrameCallback
    public void doFrame(long v) {
        c.access$getHandler$p(this.b).removeCallbacks(this);
        c.access$performTrampolineDispatch(this.b);
        c.access$performFrameDispatch(this.b, v);
    }

    @Override
    public void run() {
        c.access$performTrampolineDispatch(this.b);
        Object object0 = c.access$getLock$p(this.b);
        c c0 = this.b;
        __monitor_enter(object0);
        try {
            if(c.access$getToRunOnFrame$p(c0).isEmpty()) {
                c0.getChoreographer().removeFrameCallback(this);
                c.access$setScheduledFrameDispatch$p(c0, false);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }
}

