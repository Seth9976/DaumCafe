package kotlinx.coroutines.reactive;

import kotlin.coroutines.m;
import kotlinx.coroutines.flow.h;
import oe.b;

public final class c implements b {
    public final h b;
    public final m c;

    public c(h h0, m m0) {
        super();
        this.b = h0;
        this.c = m0;
    }

    @Override  // oe.b
    public void subscribe(oe.c c0) {
        c0.getClass();
        c0.onSubscribe(new f(this.b, c0, this.c));
    }
}

