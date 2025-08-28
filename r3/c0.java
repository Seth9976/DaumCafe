package r3;

import android.content.Context;
import android.os.Looper;
import com.google.android.exoplayer2.trackselection.m;
import com.google.android.exoplayer2.trackselection.x;
import h4.p;
import j4.Y;
import j4.a;
import j4.d;
import s3.c;

public final class c0 {
    public final Context a;
    public final a0 b;
    public d c;
    public x d;
    public G e;
    public h4.d f;
    public c g;
    public Looper h;
    public boolean i;

    public c0(Context context0) {
        this(context0, new q(context0));
    }

    public c0(Context context0, a0 a00) {
        this(context0, a00, new m(context0), new n(), p.getSingletonInstance(context0), Y.getLooper(), new c(d.DEFAULT), true, d.DEFAULT);
    }

    public c0(Context context0, a0 a00, x x0, G g0, h4.d d0, Looper looper0, c c0, boolean z, d d1) {
        super();
        this.a = context0;
        this.b = a00;
        this.d = x0;
        this.e = g0;
        this.f = d0;
        this.h = looper0;
        this.g = c0;
        this.c = d1;
    }

    public f0 build() {
        a.checkState(!this.i);
        this.i = true;
        return new f0(this.a, this.b, this.d, this.e, this.f, this.g, this.c, this.h);
    }

    public c0 setAnalyticsCollector(c c0) {
        a.checkState(!this.i);
        this.g = c0;
        return this;
    }

    public c0 setBandwidthMeter(h4.d d0) {
        a.checkState(!this.i);
        this.f = d0;
        return this;
    }

    public c0 setClock(d d0) {
        a.checkState(!this.i);
        this.c = d0;
        return this;
    }

    public c0 setLoadControl(G g0) {
        a.checkState(!this.i);
        this.e = g0;
        return this;
    }

    public c0 setLooper(Looper looper0) {
        a.checkState(!this.i);
        this.h = looper0;
        return this;
    }

    public c0 setTrackSelector(x x0) {
        a.checkState(!this.i);
        this.d = x0;
        return this;
    }

    public c0 setUseLazyPreparation(boolean z) {
        a.checkState(!this.i);
        return this;
    }
}

