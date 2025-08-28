package androidx.compose.runtime;

import H.n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.n0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.e0;

public final class g1 {
    public g1(s s0) {
        super();
    }

    public static final void access$addRunning(g1 g10, j1 j10) {
        g10.getClass();
        do {
            n n0 = (n)((StateFlowImpl)Recomposer.y).getValue();
            n n1 = n0.add(j10);
        }
        while(n0 != n1 && !((StateFlowImpl)Recomposer.y).compareAndSet(n0, n1));
    }

    public static final void access$removeRunning(g1 g10, j1 j10) {
        g10.getClass();
        do {
            n n0 = (n)((StateFlowImpl)Recomposer.y).getValue();
            n n1 = n0.remove(j10);
        }
        while(n0 != n1 && !((StateFlowImpl)Recomposer.y).compareAndSet(n0, n1));
    }

    public final void clearErrors$runtime_release() {
        Iterable iterable0 = (Iterable)((StateFlowImpl)Recomposer.y).getValue();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            i1 i10 = ((j1)object0).resetErrorState();
            if(i10 != null) {
                arrayList0.add(i10);
            }
        }
    }

    public final List getCurrentErrors$runtime_release() {
        Iterable iterable0 = (Iterable)((StateFlowImpl)Recomposer.y).getValue();
        List list0 = new ArrayList();
        for(Object object0: iterable0) {
            k1 k10 = ((j1)object0).getCurrentError();
            if(k10 != null) {
                list0.add(k10);
            }
        }
        return list0;
    }

    public final e0 getRunningRecomposers() {
        return Recomposer.y;
    }

    public final void invalidateGroupsWithKey$runtime_release(int v) {
        Recomposer.z.set(Boolean.TRUE);
        for(Object object0: ((Iterable)((StateFlowImpl)Recomposer.y).getValue())) {
            j1 j10 = (j1)object0;
            k1 k10 = j10.getCurrentError();
            if(k10 == null || ((i1)k10).getRecoverable()) {
                j10.resetErrorState();
                j10.invalidateGroupsWithKey(v);
                j10.retryFailedCompositions();
            }
        }
    }

    public final void loadStateAndComposeForHotReload$runtime_release(Object object0) {
        Recomposer.z.set(Boolean.TRUE);
        for(Object object1: ((Iterable)((StateFlowImpl)Recomposer.y).getValue())) {
            ((j1)object1).resetErrorState();
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.runtime.Recomposer.HotReloadable>");
        int v = ((List)object0).size();
        for(int v2 = 0; v2 < v; ++v2) {
            ((h1)((List)object0).get(v2)).resetContent();
        }
        int v3 = ((List)object0).size();
        for(int v1 = 0; v1 < v3; ++v1) {
            ((h1)((List)object0).get(v1)).recompose();
        }
        for(Object object2: ((Iterable)((StateFlowImpl)Recomposer.y).getValue())) {
            ((j1)object2).retryFailedCompositions();
        }
    }

    public final Object saveStateAndDisposeForHotReload$runtime_release() {
        Recomposer.z.set(Boolean.TRUE);
        Iterable iterable0 = (Iterable)((StateFlowImpl)Recomposer.y).getValue();
        Object object0 = new ArrayList();
        for(Object object1: iterable0) {
            n0.addAll(((Collection)object0), ((j1)object1).saveStateAndDisposeForHotReload());
        }
        return object0;
    }

    public final void setHotReloadEnabled$runtime_release(boolean z) {
        Recomposer.z.set(Boolean.valueOf(z));
    }
}

