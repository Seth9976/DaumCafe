package com.google.android.gms.internal.measurement;

import B4.c;
import android.app.Activity;
import u4.s;

public final class Z0 extends D0 {
    public final int f;
    public final Activity g;
    public final G0 h;

    public Z0(G0 g00, Activity activity0, int v) {
        this.f = v;
        switch(v) {
            case 1: {
                this.g = activity0;
                this.h = g00;
                super(g00.b, true);
                return;
            }
            case 2: {
                this.g = activity0;
                this.h = g00;
                super(g00.b, true);
                return;
            }
            case 3: {
                this.g = activity0;
                this.h = g00;
                super(g00.b, true);
                return;
            }
            case 4: {
                this.g = activity0;
                this.h = g00;
                super(g00.b, true);
                return;
            }
            default: {
                this.g = activity0;
                this.h = g00;
                super(g00.b, true);
            }
        }
    }

    @Override  // com.google.android.gms.internal.measurement.D0
    public final void zza() {
        switch(this.f) {
            case 0: {
                ((s0)s.checkNotNull(this.h.b.i)).onActivityResumed(c.wrap(this.g), this.c);
                return;
            }
            case 1: {
                ((s0)s.checkNotNull(this.h.b.i)).onActivityStarted(c.wrap(this.g), this.c);
                return;
            }
            case 2: {
                ((s0)s.checkNotNull(this.h.b.i)).onActivityStopped(c.wrap(this.g), this.c);
                return;
            }
            case 3: {
                ((s0)s.checkNotNull(this.h.b.i)).onActivityPaused(c.wrap(this.g), this.c);
                return;
            }
            default: {
                ((s0)s.checkNotNull(this.h.b.i)).onActivityDestroyed(c.wrap(this.g), this.c);
            }
        }
    }
}

