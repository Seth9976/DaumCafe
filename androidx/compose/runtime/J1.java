package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.flow.h;

public final class j1 implements l1 {
    public final Recomposer a;

    public j1(Recomposer recomposer0) {
        this.a = recomposer0;
        super();
    }

    @Override  // androidx.compose.runtime.l1
    public long getChangeCount() {
        return this.a.getChangeCount();
    }

    public final k1 getCurrentError() {
        Object object0 = this.a.c;
        __monitor_enter(object0);
        __monitor_exit(object0);
        return this.a.s;
    }

    @Override  // androidx.compose.runtime.l1
    public boolean getHasPendingWork() {
        return this.a.getHasPendingWork();
    }

    @Override  // androidx.compose.runtime.l1
    public h getState() {
        return this.a.getCurrentState();
    }

    public final void invalidateGroupsWithKey(int v) {
        List list0;
        Object object0 = this.a.c;
        __monitor_enter(object0);
        try {
            list0 = this.a.e();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        ArrayList arrayList0 = new ArrayList(list0.size());
        int v1 = list0.size();
        for(int v3 = 0; v3 < v1; ++v3) {
            N n0 = (N)list0.get(v3);
            z z0 = n0 instanceof z ? ((z)n0) : null;
            if(z0 != null) {
                arrayList0.add(z0);
            }
        }
        int v4 = arrayList0.size();
        for(int v2 = 0; v2 < v4; ++v2) {
            ((z)arrayList0.get(v2)).invalidateGroupsWithKey(v);
        }
    }

    public final i1 resetErrorState() {
        return Recomposer.access$resetErrorState(this.a);
    }

    public final void retryFailedCompositions() {
        Recomposer.access$retryFailedCompositions(this.a);
    }

    public final List saveStateAndDisposeForHotReload() {
        List list0;
        Object object0 = this.a.c;
        __monitor_enter(object0);
        try {
            list0 = this.a.e();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        ArrayList arrayList0 = new ArrayList(list0.size());
        int v = list0.size();
        for(int v2 = 0; v2 < v; ++v2) {
            N n0 = (N)list0.get(v2);
            z z0 = n0 instanceof z ? ((z)n0) : null;
            if(z0 != null) {
                arrayList0.add(z0);
            }
        }
        List list1 = new ArrayList(arrayList0.size());
        int v3 = arrayList0.size();
        for(int v1 = 0; v1 < v3; ++v1) {
            h1 h10 = new h1(((z)arrayList0.get(v1)));
            h10.clearContent();
            list1.add(h10);
        }
        return list1;
    }
}

