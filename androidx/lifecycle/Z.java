package androidx.lifecycle;

import androidx.core.view.J;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;

public final class z {
    public final y a;
    public final Lifecycle.State b;
    public final l c;
    public final J d;

    public z(y y0, Lifecycle.State lifecycle$State0, l l0, N0 n00) {
        A.checkNotNullParameter(y0, "lifecycle");
        A.checkNotNullParameter(lifecycle$State0, "minState");
        A.checkNotNullParameter(l0, "dispatchQueue");
        A.checkNotNullParameter(n00, "parentJob");
        super();
        this.a = y0;
        this.b = lifecycle$State0;
        this.c = l0;
        J j0 = new J(1, this, n00);
        this.d = j0;
        if(y0.getCurrentState() == Lifecycle.State.DESTROYED) {
            L0.cancel$default(n00, null, 1, null);
            this.finish();
            return;
        }
        y0.addObserver(j0);
    }

    public final void finish() {
        this.a.removeObserver(this.d);
        this.c.finish();
    }
}

