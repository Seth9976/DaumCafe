package t4;

import u4.g;

public final class p0 implements g {
    public final q0 a;

    public p0(q0 q00) {
        super();
        this.a = q00;
    }

    @Override  // u4.g
    public final void onSignOutComplete() {
        o0 o00 = new o0(this);
        this.a.m.o.post(o00);
    }
}

