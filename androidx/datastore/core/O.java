package androidx.datastore.core;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.h;

public final class o {
    public final P a;

    public o() {
        super();
        A.checkNotNull(K.INSTANCE, "null cannot be cast to non-null type androidx.datastore.core.State<T of androidx.datastore.core.DataStoreInMemoryCache>");
        this.a = f0.MutableStateFlow(K.INSTANCE);
    }

    public final H getCurrentState() {
        return (H)((StateFlowImpl)this.a).getValue();
    }

    public final h getFlow() {
        return this.a;
    }

    public final H tryUpdate(H h0) {
        H h1;
        A.checkNotNullParameter(h0, "newState");
        do {
            StateFlowImpl stateFlowImpl0 = (StateFlowImpl)this.a;
            Object object0 = stateFlowImpl0.getValue();
            h1 = (H)object0;
            if((h1 instanceof C ? true : A.areEqual(h1, K.INSTANCE))) {
                h1 = h0;
            }
            else if(!(h1 instanceof f)) {
                if(!(h1 instanceof s)) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            else if(h0.getVersion() > h1.getVersion()) {
                h1 = h0;
            }
        }
        while(!stateFlowImpl0.compareAndSet(object0, h1));
        return h1;
    }
}

