package l2;

import coil.request.e;
import coil.request.m;
import coil.request.w;

public final class d implements g {
    public final h a;
    public final m b;

    public d(h h0, m m0) {
        super();
        this.a = h0;
        this.b = m0;
    }

    @Override  // l2.g
    public void transition() {
        m m0 = this.b;
        h h0 = this.a;
        if(m0 instanceof w) {
            h0.onSuccess(((w)m0).getDrawable());
            return;
        }
        if(m0 instanceof e) {
            h0.onError(m0.getDrawable());
        }
    }
}

