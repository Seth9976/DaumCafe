package de;

import java.io.IOException;
import okio.A;
import okio.g0;
import okio.j0;
import okio.l;

public abstract class c implements g0 {
    public final A b;
    public boolean c;
    public final j d;

    public c(j j0) {
        this.d = j0;
        super();
        this.b = new A(j.access$getSource$p(j0).timeout());
    }

    @Override  // okio.g0
    public abstract void close();

    @Override  // okio.g0
    public long read(l l0, long v) {
        j j0 = this.d;
        kotlin.jvm.internal.A.checkNotNullParameter(l0, "sink");
        try {
            return j.access$getSource$p(j0).read(l0, v);
        }
        catch(IOException iOException0) {
            j0.getConnection().noNewExchanges$okhttp();
            this.responseBodyComplete();
            throw iOException0;
        }
    }

    public final void responseBodyComplete() {
        j j0 = this.d;
        if(j.access$getState$p(j0) == 6) {
            return;
        }
        if(j.access$getState$p(j0) != 5) {
            throw new IllegalStateException("state: " + j.access$getState$p(j0));
        }
        j.access$detachTimeout(j0, this.b);
        j.access$setState$p(j0, 6);
    }

    @Override  // okio.g0
    public j0 timeout() {
        return this.b;
    }
}

