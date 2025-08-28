package kotlinx.coroutines.android;

import android.view.Choreographer.FrameCallback;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.r;

public final class e implements Choreographer.FrameCallback {
    public final r b;

    public e(r r0) {
        super();
        this.b = r0;
    }

    @Override  // android.view.Choreographer$FrameCallback
    public final void doFrame(long v) {
        this.b.resumeUndispatched(j0.getMain(), v);
    }
}

