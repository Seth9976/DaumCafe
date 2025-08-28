package net.daum.android.cafe.activity.search.suggest;

import net.daum.android.cafe.util.z;

public final class h implements Runnable {
    public final i b;

    public h(i i0) {
        super();
        this.b = i0;
    }

    @Override
    public void run() {
        i i0;
        try {
            i0 = this.b;
            String s = i0.h.getCurrentQuery();
            if(z.isNotEmpty(s) && !i0.k.equals(s)) {
                i0.k = s;
                i.l(i0, s);
            }
        }
        catch(Throwable throwable0) {
            i0.m.postDelayed(i0.n, 300L);
            throw throwable0;
        }
        i0.m.postDelayed(i0.n, 300L);
    }
}

