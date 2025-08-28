package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map.Entry;

public final class T4 implements Iterator {
    public int b;
    public boolean c;
    public Iterator d;
    public final N4 e;

    public T4(N4 n40) {
        super();
        this.e = n40;
        this.b = -1;
    }

    public final Iterator a() {
        if(this.d == null) {
            this.d = this.e.d.entrySet().iterator();
        }
        return this.d;
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean hasNext() {
        return this.b + 1 < this.e.c.size() || !this.e.d.isEmpty() && this.a().hasNext();
    }

    @Override
    public final Object next() {
        this.c = true;
        int v = this.b + 1;
        this.b = v;
        N4 n40 = this.e;
        return v < n40.c.size() ? ((Map.Entry)n40.c.get(this.b)) : this.a().next();
    }

    @Override
    public final void remove() {
        if(!this.c) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.c = false;
        N4 n40 = this.e;
        n40.d();
        if(this.b < n40.c.size()) {
            int v = this.b;
            this.b = v - 1;
            n40.b(v);
            return;
        }
        this.a().remove();
    }
}

