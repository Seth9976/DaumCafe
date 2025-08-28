package androidx.lifecycle;

import kotlin.jvm.internal.A;

public final class s0 implements C {
    public final SavedStateHandlesProvider b;

    public s0(SavedStateHandlesProvider savedStateHandlesProvider0) {
        A.checkNotNullParameter(savedStateHandlesProvider0, "provider");
        super();
        this.b = savedStateHandlesProvider0;
    }

    @Override  // androidx.lifecycle.C
    public void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        A.checkNotNullParameter(f0, "source");
        A.checkNotNullParameter(lifecycle$Event0, "event");
        if(lifecycle$Event0 != Lifecycle.Event.ON_CREATE) {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + lifecycle$Event0).toString());
        }
        f0.getLifecycle().removeObserver(this);
        this.b.performRestore();
    }
}

