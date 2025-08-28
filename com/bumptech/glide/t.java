package com.bumptech.glide;

import Q2.c;
import Q2.y;

public final class t implements c {
    public final y a;
    public final u b;

    public t(u u0, y y0) {
        super();
        this.b = u0;
        this.a = y0;
    }

    @Override  // Q2.c
    public void onConnectivityChanged(boolean z) {
        if(z) {
            u u0 = this.b;
            __monitor_enter(u0);
            try {
                this.a.restartRequests();
            }
            catch(Throwable throwable0) {
                __monitor_exit(u0);
                throw throwable0;
            }
            __monitor_exit(u0);
        }
    }
}

