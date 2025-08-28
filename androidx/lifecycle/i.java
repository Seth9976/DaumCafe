package androidx.lifecycle;

import kotlin.jvm.internal.A;

public final class I {
    public Lifecycle.State a;
    public C b;

    public I(E e0, Lifecycle.State lifecycle$State0) {
        A.checkNotNullParameter(lifecycle$State0, "initialState");
        super();
        A.checkNotNull(e0);
        this.b = M.lifecycleEventObserver(e0);
        this.a = lifecycle$State0;
    }

    public final void dispatchEvent(F f0, Lifecycle.Event lifecycle$Event0) {
        A.checkNotNullParameter(lifecycle$Event0, "event");
        Lifecycle.State lifecycle$State0 = lifecycle$Event0.getTargetState();
        this.a = J.Companion.min$lifecycle_runtime_release(this.a, lifecycle$State0);
        C c0 = this.b;
        A.checkNotNull(f0);
        c0.onStateChanged(f0, lifecycle$Event0);
        this.a = lifecycle$State0;
    }

    public final C getLifecycleObserver() {
        return this.b;
    }

    public final Lifecycle.State getState() {
        return this.a;
    }

    public final void setLifecycleObserver(C c0) {
        A.checkNotNullParameter(c0, "<set-?>");
        this.b = c0;
    }

    public final void setState(Lifecycle.State lifecycle$State0) {
        A.checkNotNullParameter(lifecycle$State0, "<set-?>");
        this.a = lifecycle$State0;
    }
}

