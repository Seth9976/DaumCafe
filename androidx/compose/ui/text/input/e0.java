package androidx.compose.ui.text.input;

import android.view.Choreographer;
import java.util.concurrent.Executor;

public final class e0 implements Executor {
    public final Choreographer b;

    public e0(Choreographer choreographer0) {
        super();
        this.b = choreographer0;
    }

    @Override
    public final void execute(Runnable runnable0) {
        f0 f00 = new f0(runnable0);
        this.b.postFrameCallback(f00);
    }
}

