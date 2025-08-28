package t4;

import N4.k;
import com.google.android.gms.common.Feature;

public final class a1 extends V0 {
    public final H0 zab;

    public a1(H0 h00, k k0) {
        super(3, k0);
        this.zab = h00;
    }

    @Override  // t4.y0
    public final boolean zaa(q0 q00) {
        return this.zab.zaa.zab();
    }

    @Override  // t4.y0
    public final Feature[] zab(q0 q00) {
        return this.zab.zaa.getRequiredFeatures();
    }

    @Override  // t4.V0
    public final void zac(q0 q00) {
        ((J0)this.zab.zaa).e.a.accept(q00.zaf(), this.a);
        l l0 = this.zab.zaa.getListenerKey();
        if(l0 != null) {
            q00.zah().put(l0, this.zab);
        }
    }

    @Override  // t4.V0
    public final void zag(E e0, boolean z) {
    }
}

