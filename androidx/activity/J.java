package androidx.activity;

import androidx.lifecycle.C;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;
import kotlin.jvm.internal.A;

public final class j implements C {
    public final ComponentActivity b;

    public j(ComponentActivity componentActivity0) {
        super();
        this.b = componentActivity0;
    }

    @Override  // androidx.lifecycle.C
    public void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        A.checkNotNullParameter(f0, "source");
        A.checkNotNullParameter(lifecycle$Event0, "event");
        ComponentActivity.access$ensureViewModelStore(this.b);
        this.b.getLifecycle().removeObserver(this);
    }
}

