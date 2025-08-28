package Q3;

import j4.Y;
import j4.a;
import java.io.IOException;

public final class f implements P {
    public final Object b;
    public M c;
    public final h d;

    public f(h h0, Object object0) {
        this.d = h0;
        super();
        this.c = h0.c.withParameters(0, null, 0L);
        this.b = object0;
    }

    public final boolean a(int v, D d0) {
        D d1;
        Object object0 = this.b;
        h h0 = this.d;
        if(d0 == null) {
            d1 = null;
        }
        else {
            d1 = h0.d(object0, d0);
            if(d1 == null) {
                return false;
            }
        }
        int v1 = h0.e(v, object0);
        if(this.c.windowIndex != v1 || !Y.areEqual(this.c.mediaPeriodId, d1)) {
            this.c = h0.c.withParameters(v1, d1, 0L);
        }
        return true;
    }

    public final O b(O o0) {
        this.d.getClass();
        this.d.getClass();
        return o0;
    }

    @Override  // Q3.P
    public void onDownstreamFormatChanged(int v, D d0, O o0) {
        if(this.a(v, d0)) {
            this.c.downstreamFormatChanged(this.b(o0));
        }
    }

    @Override  // Q3.P
    public void onLoadCanceled(int v, D d0, N n0, O o0) {
        if(this.a(v, d0)) {
            this.c.loadCanceled(n0, this.b(o0));
        }
    }

    @Override  // Q3.P
    public void onLoadCompleted(int v, D d0, N n0, O o0) {
        if(this.a(v, d0)) {
            this.c.loadCompleted(n0, this.b(o0));
        }
    }

    @Override  // Q3.P
    public void onLoadError(int v, D d0, N n0, O o0, IOException iOException0, boolean z) {
        if(this.a(v, d0)) {
            this.c.loadError(n0, this.b(o0), iOException0, z);
        }
    }

    @Override  // Q3.P
    public void onLoadStarted(int v, D d0, N n0, O o0) {
        if(this.a(v, d0)) {
            this.c.loadStarted(n0, this.b(o0));
        }
    }

    @Override  // Q3.P
    public void onMediaPeriodCreated(int v, D d0) {
        if(this.a(v, d0)) {
            D d1 = (D)a.checkNotNull(this.c.mediaPeriodId);
            if(this.d.h(d1)) {
                this.c.mediaPeriodCreated();
            }
        }
    }

    @Override  // Q3.P
    public void onMediaPeriodReleased(int v, D d0) {
        if(this.a(v, d0)) {
            D d1 = (D)a.checkNotNull(this.c.mediaPeriodId);
            if(this.d.h(d1)) {
                this.c.mediaPeriodReleased();
            }
        }
    }

    @Override  // Q3.P
    public void onReadingStarted(int v, D d0) {
        if(this.a(v, d0)) {
            this.c.readingStarted();
        }
    }

    @Override  // Q3.P
    public void onUpstreamDiscarded(int v, D d0, O o0) {
        if(this.a(v, d0)) {
            this.c.upstreamDiscarded(this.b(o0));
        }
    }
}

