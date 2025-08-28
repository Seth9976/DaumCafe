package r;

import android.view.View;

public final class q1 implements Runnable {
    public final View b;
    public final v1 c;

    public q1(v1 v10, View view0) {
        super();
        this.c = v10;
        this.b = view0;
    }

    @Override
    public void run() {
        int v = this.b.getLeft();
        int v1 = this.c.getWidth();
        int v2 = this.b.getWidth();
        this.c.smoothScrollTo(v - (v1 - v2) / 2, 0);
        this.c.b = null;
    }
}

