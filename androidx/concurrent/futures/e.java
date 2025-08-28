package androidx.concurrent.futures;

import com.google.common.util.concurrent.l1;

public final class e implements Runnable {
    public final n b;
    public final l1 c;

    public e(n n0, l1 l10) {
        super();
        this.b = n0;
        this.c = l10;
    }

    @Override
    public void run() {
        if(this.b.b != this) {
            return;
        }
        Object object0 = h.f(this.c);
        if(h.g.c(this.b, this, object0)) {
            h.c(this.b);
        }
    }
}

