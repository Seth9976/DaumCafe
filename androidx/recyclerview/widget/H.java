package androidx.recyclerview.widget;

import java.util.Collections;
import java.util.List;

public final class h implements Runnable {
    public final J b;
    public final i c;

    public h(i i0, J j0) {
        super();
        this.c = i0;
        this.b = j0;
    }

    @Override
    public void run() {
        i i0 = this.c;
        l l0 = i0.f;
        if(l0.g == i0.d) {
            List list0 = l0.f;
            l0.e = i0.c;
            l0.f = Collections.unmodifiableList(i0.c);
            this.b.dispatchUpdatesTo(l0.a);
            l0.a(list0, i0.e);
        }
    }
}

