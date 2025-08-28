package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.y;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class j {
    public static final i Companion;
    public final k a;
    public final h b;
    public boolean c;

    static {
        j.Companion = new i(null);
    }

    public j(k k0, s s0) {
        super();
        this.a = k0;
        this.b = new h();
    }

    public static final j create(k k0) {
        return j.Companion.create(k0);
    }

    public final h getSavedStateRegistry() {
        return this.b;
    }

    public final void performAttach() {
        k k0 = this.a;
        y y0 = k0.getLifecycle();
        if(y0.getCurrentState() != Lifecycle.State.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner\'s initialization stage");
        }
        y0.addObserver(new d(k0));
        this.b.performAttach$savedstate_release(y0);
        this.c = true;
    }

    public final void performRestore(Bundle bundle0) {
        if(!this.c) {
            this.performAttach();
        }
        y y0 = this.a.getLifecycle();
        if(y0.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + y0.getCurrentState()).toString());
        }
        this.b.performRestore$savedstate_release(bundle0);
    }

    public final void performSave(Bundle bundle0) {
        A.checkNotNullParameter(bundle0, "outBundle");
        this.b.performSave(bundle0);
    }
}

