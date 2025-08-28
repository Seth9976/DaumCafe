package net.daum.android.cafe.activity.myfeed.subscribe;

import Ld.e;

public final class j implements Runnable {
    public final int b;
    public final e c;

    public j(e e0, int v) {
        this.b = v;
        this.c = e0;
        super();
    }

    @Override
    public final void run() {
        e e0 = this.c;
        if(this.b != 0) {
            e0.showLoadMoreRetryBtn(true);
            return;
        }
        e0.showLoadMoreRetryBtn(false);
    }
}

