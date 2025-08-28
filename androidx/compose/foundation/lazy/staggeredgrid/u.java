package androidx.compose.foundation.lazy.staggeredgrid;

import U7.l;
import U7.p;
import androidx.compose.foundation.lazy.layout.J;
import androidx.compose.foundation.lazy.layout.K;
import androidx.compose.foundation.lazy.layout.V;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.D1;
import androidx.compose.runtime.snapshots.k;
import java.util.List;
import kotlin.collections.b0;

public final class u {
    public static final int $stable = 8;
    public final p a;
    public int[] b;
    public final A0 c;
    public int[] d;
    public final A0 e;
    public boolean f;
    public Object g;
    public final V h;

    public u(int[] arr_v, int[] arr_v1, p p0) {
        super();
        this.a = p0;
        this.b = arr_v;
        this.c = D1.mutableIntStateOf(u.a(arr_v));
        this.d = arr_v1;
        this.e = D1.mutableIntStateOf(u.b(arr_v, arr_v1));
        Integer integer0 = b0.minOrNull(arr_v);
        this.h = new V((integer0 == null ? 0 : ((int)integer0)), 90, 200);
    }

    public static int a(int[] arr_v) {
        int v = 0x7FFFFFFF;
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            int v2 = arr_v[v1];
            if(v2 <= 0) {
                return 0;
            }
            if(v > v2) {
                v = v2;
            }
        }
        return v == 0x7FFFFFFF ? 0 : v;
    }

    public static int b(int[] arr_v, int[] arr_v1) {
        int v = u.a(arr_v);
        int v1 = 0x7FFFFFFF;
        for(int v2 = 0; v2 < arr_v1.length; ++v2) {
            if(arr_v[v2] == v) {
                v1 = Math.min(v1, arr_v1[v2]);
            }
        }
        return v1 == 0x7FFFFFFF ? 0 : v1;
    }

    public final int getIndex() {
        return this.c.getIntValue();
    }

    public final int[] getIndices() {
        return this.b;
    }

    public final V getNearestRangeState() {
        return this.h;
    }

    public final int getScrollOffset() {
        return this.e.getIntValue();
    }

    public final int[] getScrollOffsets() {
        return this.d;
    }

    public final void requestPositionAndForgetLastKnownKey(int v, int v1) {
        int[] arr_v = (int[])this.a.invoke(v, ((int)this.b.length));
        int[] arr_v1 = new int[arr_v.length];
        for(int v2 = 0; v2 < arr_v.length; ++v2) {
            arr_v1[v2] = v1;
        }
        this.b = arr_v;
        int v3 = u.a(arr_v);
        this.c.setIntValue(v3);
        this.d = arr_v1;
        int v4 = u.b(arr_v, arr_v1);
        this.e.setIntValue(v4);
        this.h.update(v);
        this.g = null;
    }

    public final void updateFromMeasureResult(r r0) {
        l l0;
        Object object0;
        int v = u.a(r0.getFirstVisibleItemIndices());
        List list0 = r0.getVisibleItemsInfo();
        int v1 = list0.size();
        for(int v2 = 0; true; ++v2) {
            object0 = null;
            l0 = null;
            if(v2 >= v1) {
                break;
            }
            Object object1 = list0.get(v2);
            if(((t)object1).getIndex() == v) {
                object0 = object1;
                break;
            }
        }
        this.g = ((t)object0) == null ? null : ((t)object0).getKey();
        this.h.update(v);
        if(this.f || r0.getTotalItemsCount() > 0) {
            this.f = true;
            k k0 = androidx.compose.runtime.snapshots.l.Companion;
            androidx.compose.runtime.snapshots.l l1 = k0.getCurrentThreadSnapshot();
            if(l1 != null) {
                l0 = l1.getReadObserver();
            }
            androidx.compose.runtime.snapshots.l l2 = k0.makeCurrentNonObservable(l1);
            try {
                int[] arr_v = r0.getFirstVisibleItemIndices();
                int[] arr_v1 = r0.getFirstVisibleItemScrollOffsets();
                this.b = arr_v;
                int v3 = u.a(arr_v);
                this.c.setIntValue(v3);
                this.d = arr_v1;
                int v4 = u.b(arr_v, arr_v1);
                this.e.setIntValue(v4);
            }
            catch(Throwable throwable0) {
                k0.restoreNonObservable(l1, l2, l0);
                throw throwable0;
            }
            k0.restoreNonObservable(l1, l2, l0);
        }
    }

    public final void updateScrollOffset(int[] arr_v) {
        this.d = arr_v;
        int v = u.b(this.b, arr_v);
        this.e.setIntValue(v);
    }

    public final int[] updateScrollPositionIfTheFirstItemWasMoved(J j0, int[] arr_v) {
        Object object0 = this.g;
        int v = 0;
        Integer integer0 = b0.getOrNull(arr_v, 0);
        if(integer0 != null) {
            v = (int)integer0;
        }
        int v1 = K.findIndexByKey(j0, object0, v);
        if(!b0.contains(arr_v, v1)) {
            this.h.update(v1);
            k k0 = androidx.compose.runtime.snapshots.l.Companion;
            androidx.compose.runtime.snapshots.l l0 = k0.getCurrentThreadSnapshot();
            l l1 = l0 == null ? null : l0.getReadObserver();
            androidx.compose.runtime.snapshots.l l2 = k0.makeCurrentNonObservable(l0);
            try {
                arr_v = (int[])this.a.invoke(v1, ((int)arr_v.length));
            }
            catch(Throwable throwable0) {
                k0.restoreNonObservable(l0, l2, l1);
                throw throwable0;
            }
            k0.restoreNonObservable(l0, l2, l1);
            this.b = arr_v;
            int v2 = u.a(arr_v);
            this.c.setIntValue(v2);
            return arr_v;
        }
        return arr_v;
    }
}

