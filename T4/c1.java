package t4;

import N4.k;
import com.google.android.gms.common.Feature;

public final class c1 extends V0 {
    public final l zab;

    public c1(l l0, k k0) {
        super(4, k0);
        this.zab = l0;
    }

    @Override  // t4.y0
    public final boolean zaa(q0 q00) {
        H0 h00 = (H0)q00.zah().get(this.zab);
        return h00 != null && h00.zaa.zab();
    }

    @Override  // t4.y0
    public final Feature[] zab(q0 q00) {
        H0 h00 = (H0)q00.zah().get(this.zab);
        return h00 == null ? null : h00.zaa.getRequiredFeatures();
    }

    @Override  // t4.V0
    public final void zac(q0 q00) {
        H0 h00 = (H0)q00.zah().remove(this.zab);
        k k0 = this.a;
        if(h00 != null) {
            ((K0)h00.zab).b.b.accept(q00.zaf(), k0);
            h00.zaa.clearListener();
            return;
        }
        k0.trySetResult(Boolean.FALSE);
    }

    @Override  // t4.V0
    public final void zag(E e0, boolean z) {
    }
}

