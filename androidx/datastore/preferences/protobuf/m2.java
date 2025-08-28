package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map.Entry;

public final class m2 implements Iterator {
    public int b;
    public boolean c;
    public Iterator d;
    public final o2 e;

    public m2(o2 o20) {
        super();
        this.e = o20;
        this.b = -1;
    }

    public final Iterator a() {
        if(this.d == null) {
            this.d = this.e.c.entrySet().iterator();
        }
        return this.d;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean hasNext() {
        return this.b + 1 < this.e.b.size() || !this.e.c.isEmpty() && this.a().hasNext();
    }

    @Override
    public Object next() {
        return this.next();
    }

    public Map.Entry next() {
        this.c = true;
        int v = this.b + 1;
        this.b = v;
        o2 o20 = this.e;
        return v < o20.b.size() ? ((Map.Entry)o20.b.get(this.b)) : this.a().next();
    }

    @Override
    public void remove() {
        if(!this.c) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.c = false;
        o2 o20 = this.e;
        o20.b();
        if(this.b < o20.b.size()) {
            int v = this.b;
            this.b = v - 1;
            o20.d(v);
            return;
        }
        this.a().remove();
    }
}

