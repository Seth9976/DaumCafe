package androidx.compose.ui.platform;

import U7.l;
import android.view.Choreographer.FrameCallback;
import kotlin.Result;
import kotlin.r;
import kotlinx.coroutines.s;

public final class k0 implements Choreographer.FrameCallback {
    public final s b;
    public final l c;

    public k0(s s0, AndroidUiFrameClock androidUiFrameClock0, l l0) {
        super();
        this.b = s0;
        this.c = l0;
    }

    @Override  // android.view.Choreographer$FrameCallback
    public final void doFrame(long v) {
        Object object0;
        try {
            object0 = Result.constructor-impl(this.c.invoke(v));
        }
        catch(Throwable throwable0) {
            object0 = Result.constructor-impl(r.createFailure(throwable0));
        }
        this.b.resumeWith(object0);
    }
}

