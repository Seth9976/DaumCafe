package me.saket.telephoto.zoomable.coil;

import coil.disk.c;
import coil.disk.n;
import java.io.Closeable;
import o7.k;

public final class i implements Closeable {
    public final int b;
    public final Object c;

    public i(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override
    public final void close() {
        if(this.b != 0) {
            ((k)this.c).dispatchOnCleared();
            return;
        }
        ((n)(((c)this.c))).close();
    }
}

