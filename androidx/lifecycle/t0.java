package androidx.lifecycle;

import androidx.savedstate.h;
import java.io.Closeable;
import kotlin.jvm.internal.A;

public final class t0 implements C, Closeable {
    public final String b;
    public final r0 c;
    public boolean d;

    public t0(String s, r0 r00) {
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(r00, "handle");
        super();
        this.b = s;
        this.c = r00;
    }

    public final void attachToLifecycle(h h0, y y0) {
        A.checkNotNullParameter(h0, "registry");
        A.checkNotNullParameter(y0, "lifecycle");
        if(this.d) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.d = true;
        y0.addObserver(this);
        h0.registerSavedStateProvider(this.b, this.c.savedStateProvider());
    }

    @Override
    public void close() {
    }

    public final r0 getHandle() {
        return this.c;
    }

    public final boolean isAttached() {
        return this.d;
    }

    @Override  // androidx.lifecycle.C
    public void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        A.checkNotNullParameter(f0, "source");
        A.checkNotNullParameter(lifecycle$Event0, "event");
        if(lifecycle$Event0 == Lifecycle.Event.ON_DESTROY) {
            this.d = false;
            f0.getLifecycle().removeObserver(this);
        }
    }
}

