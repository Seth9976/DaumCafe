package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;

public final class j2 implements Iterator {
    public int b;
    public Iterator c;
    public final o2 d;

    public j2(o2 o20) {
        super();
        this.d = o20;
        this.b = o20.b.size();
    }

    public final Iterator a() {
        if(this.c == null) {
            this.c = this.d.f.entrySet().iterator();
        }
        return this.c;
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean hasNext() {
        return this.b > 0 && this.b <= this.d.b.size() || this.a().hasNext();
    }

    @Override
    public Object next() {
        return this.next();
    }

    public Map.Entry next() {
        if(this.a().hasNext()) {
            return this.a().next();
        }
        List list0 = this.d.b;
        int v = this.b - 1;
        this.b = v;
        return (Map.Entry)list0.get(v);
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
}

