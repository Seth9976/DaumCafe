package androidx.lifecycle;

import kotlin.jvm.internal.A;

public final class z0 implements Runnable {
    public final J b;
    public final Lifecycle.Event c;
    public boolean d;

    public z0(J j0, Lifecycle.Event lifecycle$Event0) {
        A.checkNotNullParameter(j0, "registry");
        A.checkNotNullParameter(lifecycle$Event0, "event");
        super();
        this.b = j0;
        this.c = lifecycle$Event0;
    }

    public final Lifecycle.Event getEvent() {
        return this.c;
    }

    @Override
    public void run() {
        if(!this.d) {
            this.b.handleLifecycleEvent(this.c);
            this.d = true;
        }
    }
}

