package androidx.compose.ui.platform;

import android.view.Choreographer.FrameCallback;

public final class h0 implements Choreographer.FrameCallback, Runnable {
    public final i0 b;

    public h0(i0 i00) {
        super();
        this.b = i00;
    }

    @Override  // android.view.Choreographer$FrameCallback
    public void doFrame(long v) {
        i0.access$getHandler$p(this.b).removeCallbacks(this);
        i0.access$performTrampolineDispatch(this.b);
        i0.access$performFrameDispatch(this.b, v);
    }

    @Override
    public void run() {
        i0.access$performTrampolineDispatch(this.b);
        Object object0 = i0.access$getLock$p(this.b);
        i0 i00 = this.b;
        __monitor_enter(object0);
        try {
            if(i0.access$getToRunOnFrame$p(i00).isEmpty()) {
                i00.getChoreographer().removeFrameCallback(this);
                i0.access$setScheduledFrameDispatch$p(i00, false);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }
}

