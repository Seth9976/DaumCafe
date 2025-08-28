package androidx.compose.material3.internal;

import U7.l;
import androidx.lifecycle.C;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;

public final class a implements C {
    public final l b;

    public a(l l0) {
        super();
        this.b = l0;
    }

    @Override  // androidx.lifecycle.C
    public final void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        AccessibilityServiceStateProvider_androidKt.ObserveState.3.1.invoke$lambda$0(this.b, f0, lifecycle$Event0);
    }
}

