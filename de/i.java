package de;

import B.e;
import kotlin.jvm.internal.A;
import okio.l;

public final class i extends c {
    public boolean e;

    public i(j j0) {
        super(j0);
    }

    @Override  // de.c
    public void close() {
        if(this.c) {
            return;
        }
        if(!this.e) {
            this.responseBodyComplete();
        }
        this.c = true;
    }

    @Override  // de.c
    public long read(l l0, long v) {
        A.checkNotNullParameter(l0, "sink");
        if(v < 0L) {
            throw new IllegalArgumentException(e.m(v, "byteCount < 0: ").toString());
        }
        if(this.c) {
            throw new IllegalStateException("closed");
        }
        if(this.e) {
            return -1L;
        }
        long v1 = super.read(l0, v);
        if(v1 == -1L) {
            this.e = true;
            this.responseBodyComplete();
            return -1L;
        }
        return v1;
    }
}

