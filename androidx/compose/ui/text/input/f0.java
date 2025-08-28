package androidx.compose.ui.text.input;

import android.view.Choreographer.FrameCallback;

public final class f0 implements Choreographer.FrameCallback {
    public final Runnable b;

    public f0(Runnable runnable0) {
        super();
        this.b = runnable0;
    }

    @Override  // android.view.Choreographer$FrameCallback
    public final void doFrame(long v) {
        this.b.run();
    }
}

