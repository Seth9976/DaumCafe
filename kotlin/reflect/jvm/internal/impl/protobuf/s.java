package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Iterator;
import java.util.Map.Entry;

public final class S implements Iterator {
    public int b;
    public boolean c;
    public Iterator d;
    public final U e;

    public S(U u0) {
        super();
        this.e = u0;
        this.b = -1;
    }

    public final Iterator a() {
        if(this.d == null) {
            this.d = this.e.d.entrySet().iterator();
        }
        return this.d;
    }

    @Override
    public boolean hasNext() {
        return this.b + 1 < this.e.c.size() || this.a().hasNext();
    }

    @Override
    public Object next() {
        return this.next();
    }

    public Map.Entry next() {
        this.c = true;
        int v = this.b + 1;
        this.b = v;
        U u0 = this.e;
        return v < u0.c.size() ? ((Map.Entry)u0.c.get(this.b)) : this.a().next();
    }

    @Override
    public void remove() {
        if(!this.c) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.c = false;
        U u0 = this.e;
        u0.b();
        if(this.b < u0.c.size()) {
            int v = this.b;
            this.b = v - 1;
            u0.d(v);
            return;
        }
        this.a().remove();
    }
}

