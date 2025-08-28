package kotlinx.coroutines.sync;

import kotlin.coroutines.m;
import kotlinx.coroutines.internal.K;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.selects.o;

public final class c implements o {
    public final MutexImpl b;
    public final Object owner;
    public final o select;

    public c(MutexImpl mutexImpl0, o o0, Object object0) {
        this.b = mutexImpl0;
        super();
        this.select = o0;
        this.owner = object0;
    }

    @Override  // kotlinx.coroutines.selects.o
    public void disposeOnCompletion(l0 l00) {
        this.select.disposeOnCompletion(l00);
    }

    @Override  // kotlinx.coroutines.selects.o
    public m getContext() {
        return this.select.getContext();
    }

    @Override  // kotlinx.coroutines.selects.o
    public void invokeOnCancellation(K k0, int v) {
        this.select.invokeOnCancellation(k0, v);
    }

    @Override  // kotlinx.coroutines.selects.o
    public void selectInRegistrationPhase(Object object0) {
        MutexImpl.j.set(this.b, this.owner);
        this.select.selectInRegistrationPhase(object0);
    }

    @Override  // kotlinx.coroutines.selects.o
    public boolean trySelect(Object object0, Object object1) {
        boolean z = this.select.trySelect(object0, object1);
        if(z) {
            MutexImpl.j.set(this.b, this.owner);
        }
        return z;
    }
}

