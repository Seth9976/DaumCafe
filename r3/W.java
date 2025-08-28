package r3;

import androidx.glance.session.m;
import com.google.android.exoplayer2.trackselection.x;
import java.util.concurrent.CopyOnWriteArrayList;

public final class w implements Runnable {
    public final K b;
    public final CopyOnWriteArrayList c;
    public final x d;
    public final boolean e;
    public final int f;
    public final int g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;

    public w(K k0, K k1, CopyOnWriteArrayList copyOnWriteArrayList0, x x0, boolean z, int v, int v1, boolean z1, boolean z2, boolean z3) {
        super();
        this.b = k0;
        this.c = new CopyOnWriteArrayList(copyOnWriteArrayList0);
        this.d = x0;
        this.e = z;
        this.f = v;
        this.g = v1;
        this.h = z1;
        this.n = z2;
        this.o = z3;
        boolean z4 = false;
        this.i = k1.playbackState != k0.playbackState;
        this.j = k1.playbackError != k0.playbackError && k0.playbackError != null;
        this.k = k1.timeline != k0.timeline;
        this.l = k1.isLoading != k0.isLoading;
        if(k1.trackSelectorResult != k0.trackSelectorResult) {
            z4 = true;
        }
        this.m = z4;
    }

    @Override
    public void run() {
        CopyOnWriteArrayList copyOnWriteArrayList0 = this.c;
        if(this.k || this.g == 0) {
            r3.x.b(copyOnWriteArrayList0, new v(this, 0));
        }
        if(this.e) {
            r3.x.b(copyOnWriteArrayList0, new v(this, 1));
        }
        if(this.j) {
            r3.x.b(copyOnWriteArrayList0, new v(this, 2));
        }
        if(this.m) {
            this.d.onSelectionActivated(this.b.trackSelectorResult.info);
            r3.x.b(copyOnWriteArrayList0, new v(this, 3));
        }
        if(this.l) {
            r3.x.b(copyOnWriteArrayList0, new v(this, 4));
        }
        if(this.i) {
            r3.x.b(copyOnWriteArrayList0, new v(this, 5));
        }
        if(this.o) {
            r3.x.b(copyOnWriteArrayList0, new v(this, 6));
        }
        if(this.h) {
            r3.x.b(copyOnWriteArrayList0, new m(24));
        }
    }
}

