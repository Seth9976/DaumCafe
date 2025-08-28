package Tc;

import U7.a;
import U7.l;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

public final class i implements a {
    public final j b;
    public final l c;
    public final l d;

    public i(j j0, l l0, l l1) {
        this.b = j0;
        this.c = l0;
        this.d = l1;
        super();
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        SnapshotStateList snapshotStateList0 = this.b.getItems();
        int v = 0;
        for(Object object0: snapshotStateList0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            A.reifiedOperationMarker(3, "R");
            if(object0 != null && ((Boolean)this.c.invoke(object0)).booleanValue()) {
                snapshotStateList0.set(v, this.d.invoke(object0));
            }
            ++v;
        }
    }
}

