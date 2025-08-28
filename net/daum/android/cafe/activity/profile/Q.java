package net.daum.android.cafe.activity.profile;

import Ld.e;

public final class q implements Runnable {
    public final int b;
    public final e c;

    public q(e e0, int v) {
        this.b = v;
        this.c = e0;
        super();
    }

    @Override
    public final void run() {
        switch(this.b) {
            case 0: {
                this.c.showLoadMoreRetryBtn(true);
                return;
            }
            case 1: {
                this.c.setLoadMore(true);
                return;
            }
            case 2: {
                this.c.showLoadMoreRetryBtn(true);
                return;
            }
            case 3: {
                this.c.showLoadMoreRetryBtn(true);
                return;
            }
            default: {
                this.c.showLoadMoreRetryBtn(true);
            }
        }
    }
}

