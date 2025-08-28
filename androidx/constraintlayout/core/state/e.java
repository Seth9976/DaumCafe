package androidx.constraintlayout.core.state;

import k0.d;
import k0.i;
import l0.b;
import l0.c;
import m0.H;

public final class e {
    public final g a;
    public final g b;
    public final g c;
    public final d d;
    public boolean e;
    public final i f;
    public final i g;
    public final i h;
    public final m0.i i;
    public int j;

    public e() {
        super();
        this.e = true;
        this.i = new m0.i();
        this.j = -1;
        g g0 = new g();
        this.a = g0;
        g g1 = new g();
        this.b = g1;
        g g2 = new g();
        this.c = g2;
        i i0 = new i(g0);
        this.f = i0;
        i i1 = new i(g1);
        this.g = i1;
        this.h = new i(g2);
        d d0 = new d(i0);
        this.d = d0;
        d0.setStart(i0);
        d0.setEnd(i1);
    }

    public g getFrame(int v) {
        if(v == 0) {
            return this.a;
        }
        return v == 1 ? this.b : this.c;
    }

    public void interpolate(int v, int v1, float f, f f1) {
        this.j = v1;
        if(this.e) {
            this.d.setup(v, v1, 1.0f, System.nanoTime());
            this.e = false;
        }
        g.interpolate(v, v1, this.c, this.a, this.b, f1, f);
        this.c.interpolatedPos = f;
        this.d.interpolate(this.h, f, System.nanoTime(), this.i);
    }

    public void setKeyAttribute(H h0) {
        b b0 = new b();
        h0.applyDelta(b0);
        this.d.addKey(b0);
    }

    public void setKeyAttribute(H h0, k0.b[] arr_b) {
        b b0 = new b();
        h0.applyDelta(b0);
        if(arr_b != null) {
            for(int v = 0; v < arr_b.length; ++v) {
                b0.mCustom.put(arr_b[v].getName(), arr_b[v]);
            }
        }
        this.d.addKey(b0);
    }

    public void setKeyCycle(H h0) {
        c c0 = new c();
        h0.applyDelta(c0);
        this.d.addKey(c0);
    }

    public void setKeyPosition(H h0) {
        l0.d d0 = new l0.d();
        h0.applyDelta(d0);
        this.d.addKey(d0);
    }

    public void setPathRelative(e e0) {
        this.d.setupRelative(e0.d);
    }

    public void update(n0.f f0, int v) {
        d d0 = this.d;
        if(v == 0) {
            this.a.update(f0);
            this.f.updateMotion(this.f);
            d0.setStart(this.f);
            this.e = true;
            return;
        }
        if(v == 1) {
            this.b.update(f0);
            d0.setEnd(this.g);
            this.e = true;
        }
    }
}

