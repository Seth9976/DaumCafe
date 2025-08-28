package t4;

import java.lang.ref.WeakReference;

public final class d0 extends v0 {
    public final WeakReference a;

    public d0(e0 e00) {
        super();
        this.a = new WeakReference(e00);
    }

    @Override  // t4.v0
    public final void zaa() {
        e0 e00 = (e0)this.a.get();
        if(e00 == null) {
            return;
        }
        e0.b(e00);
    }
}

