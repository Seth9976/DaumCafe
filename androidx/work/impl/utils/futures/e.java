package androidx.work.impl.utils.futures;

import com.google.common.util.concurrent.l1;

public final class e implements Runnable {
    public final i b;
    public final l1 c;

    public e(i i0, l1 l10) {
        super();
        this.b = i0;
        this.c = l10;
    }

    @Override
    public void run() {
        if(this.b.b != this) {
            return;
        }
        Object object0 = h.e(this.c);
        if(h.g.i(this.b, this, object0)) {
            h.b(this.b);
        }
    }
}

