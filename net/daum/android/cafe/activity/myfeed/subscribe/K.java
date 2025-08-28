package net.daum.android.cafe.activity.myfeed.subscribe;

import Ld.e;

public final class k implements Runnable {
    public final int b;
    public final e c;
    public final boolean d;

    public k(e e0, boolean z, int v) {
        this.b = v;
        this.c = e0;
        this.d = z;
        super();
    }

    @Override
    public final void run() {
        boolean z = this.d;
        e e0 = this.c;
        switch(this.b) {
            case 0: {
                e0.setLoadMore(z);
                return;
            }
            case 1: {
                e0.setLoadMore(z);
                return;
            }
            default: {
                e0.setLoadMore(z);
            }
        }
    }
}

