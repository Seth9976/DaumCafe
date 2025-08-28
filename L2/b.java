package l2;

import android.graphics.drawable.Drawable;
import coil.request.e;
import coil.request.m;
import coil.request.w;
import kotlin.jvm.internal.s;

public final class b implements g {
    public final h a;
    public final m b;
    public final int c;
    public final boolean d;

    public b(h h0, m m0) {
        this(h0, m0, 0, false, 12, null);
    }

    public b(h h0, m m0, int v) {
        this(h0, m0, v, false, 8, null);
    }

    public b(h h0, m m0, int v, boolean z) {
        super();
        this.a = h0;
        this.b = m0;
        this.c = v;
        this.d = z;
        if(v <= 0) {
            throw new IllegalArgumentException("durationMillis must be > 0.");
        }
    }

    public b(h h0, m m0, int v, boolean z, int v1, s s0) {
        if((v1 & 4) != 0) {
            v = 100;
        }
        if((v1 & 8) != 0) {
            z = false;
        }
        this(h0, m0, v, z);
    }

    public final int getDurationMillis() {
        return this.c;
    }

    public final boolean getPreferExactIntrinsicSize() {
        return this.d;
    }

    @Override  // l2.g
    public void transition() {
        h h0 = this.a;
        Drawable drawable0 = h0.getDrawable();
        m m0 = this.b;
        f2.b b0 = new f2.b(drawable0, m0.getDrawable(), m0.getRequest().getScale(), this.c, !(m0 instanceof w) || !((w)m0).isPlaceholderCached(), this.d);
        if(m0 instanceof w) {
            h0.onSuccess(b0);
            return;
        }
        if(m0 instanceof e) {
            h0.onError(b0);
        }
    }
}

