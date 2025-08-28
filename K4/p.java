package k4;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.WindowManager;
import j4.Y;

public final class p {
    public final WindowManager a;
    public final o b;
    public final n c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public long j;
    public long k;
    public long l;

    public p() {
        this(null);
    }

    public p(Context context0) {
        super();
        n n0 = null;
        if(context0 == null) {
            this.a = null;
        }
        else {
            context0 = context0.getApplicationContext();
            this.a = (WindowManager)context0.getSystemService("window");
        }
        if(this.a == null) {
            this.c = null;
            this.b = null;
        }
        else {
            if(Y.SDK_INT >= 17) {
                DisplayManager displayManager0 = (DisplayManager)context0.getSystemService("display");
                if(displayManager0 != null) {
                    n0 = new n(this, displayManager0);
                }
            }
            this.c = n0;
            this.b = o.getInstance();
        }
        this.d = 0x8000000000000001L;
        this.e = 0x8000000000000001L;
    }

    public final void a() {
        Display display0 = this.a.getDefaultDisplay();
        if(display0 != null) {
            long v = (long)(1000000000.0 / ((double)display0.getRefreshRate()));
            this.d = v;
            this.e = v * 80L / 100L;
        }
    }

    public long adjustReleaseTime(long v, long v1) {
        long v9;
        long v5;
        long v4;
        if(this.i) {
            if(v != this.f) {
                ++this.l;
                this.g = this.h;
            }
            long v2 = this.l;
            if(Long.compare(v2, 6L) >= 0) {
                long v3 = this.k;
                v4 = this.g + (1000L * v - v3) / v2;
                if(Math.abs(v1 - this.j - (v4 - v3)) > 20000000L) {
                    this.i = false;
                    v5 = v1;
                    v4 = 1000L * v;
                }
                else {
                    v5 = this.j + v4 - this.k;
                }
            }
            else {
                if(Math.abs(v1 - this.j - (1000L * v - this.k)) > 20000000L) {
                    this.i = false;
                }
                v5 = v1;
                v4 = 1000L * v;
            }
        }
        else {
            v5 = v1;
            v4 = 1000L * v;
        }
        if(!this.i) {
            this.k = 1000L * v;
            this.j = v1;
            this.l = 0L;
            this.i = true;
        }
        this.f = v;
        this.h = v4;
        o o0 = this.b;
        if(o0 != null && this.d != 0x8000000000000001L) {
            long v6 = o0.sampledVsyncTimeNs;
            if(v6 == 0x8000000000000001L) {
                return v5;
            }
            long v7 = this.d;
            long v8 = (v5 - v6) / v7 * v7 + v6;
            if(v5 <= v8) {
                v9 = v8 - v7;
            }
            else {
                v9 = v8;
                v8 = v7 + v8;
            }
            if(v8 - v5 >= v5 - v9) {
                v8 = v9;
            }
            return v8 - this.e;
        }
        return v5;
    }

    public void disable() {
        if(this.a != null) {
            n n0 = this.c;
            if(n0 != null) {
                n0.unregister();
            }
            this.b.removeObserver();
        }
    }

    public void enable() {
        this.i = false;
        if(this.a != null) {
            this.b.addObserver();
            n n0 = this.c;
            if(n0 != null) {
                n0.register();
            }
            this.a();
        }
    }
}

