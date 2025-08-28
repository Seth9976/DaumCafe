package androidx.lifecycle;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.j;

public abstract class y {
    public AtomicReference a;

    public y() {
        super();
        this.a = new AtomicReference(null);
    }

    public abstract void addObserver(E arg1);

    public abstract Lifecycle.State getCurrentState();

    public e0 getCurrentStateFlow() {
        P p0 = f0.MutableStateFlow(this.getCurrentState());
        this.addObserver(new D(p0, 1));
        return j.asStateFlow(p0);
    }

    public final AtomicReference getInternalScopeRef() {
        return this.a;
    }

    public abstract void removeObserver(E arg1);

    public final void setInternalScopeRef(AtomicReference atomicReference0) {
        A.checkNotNullParameter(atomicReference0, "<set-?>");
        this.a = atomicReference0;
    }
}

