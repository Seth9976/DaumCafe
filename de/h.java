package de;

import Zd.c;
import okio.A;
import okio.e0;
import okio.j0;
import okio.l;

public final class h implements e0 {
    public final A b;
    public boolean c;
    public final j d;

    public h(j j0) {
        this.d = j0;
        super();
        this.b = new A(j.access$getSink$p(j0).timeout());
    }

    @Override  // okio.e0
    public void close() {
        if(this.c) {
            return;
        }
        this.c = true;
        j.access$detachTimeout(this.d, this.b);
        j.access$setState$p(this.d, 3);
    }

    @Override  // okio.e0
    public void flush() {
        if(this.c) {
            return;
        }
        j.access$getSink$p(this.d).flush();
    }

    @Override  // okio.e0
    public j0 timeout() {
        return this.b;
    }

    @Override  // okio.e0
    public void write(l l0, long v) {
        kotlin.jvm.internal.A.checkNotNullParameter(l0, "source");
        if(this.c) {
            throw new IllegalStateException("closed");
        }
        c.checkOffsetAndCount(l0.size(), 0L, v);
        j.access$getSink$p(this.d).write(l0, v);
    }
}

