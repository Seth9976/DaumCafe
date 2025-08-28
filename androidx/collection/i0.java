package androidx.collection;

import V7.c;
import java.util.Iterator;
import kotlin.sequences.x;

public final class i0 implements c, Iterator {
    public final Iterator b;
    public int c;
    public final l0 d;

    public i0(l0 l00) {
        super();
        this.d = l00;
        this.b = x.iterator(new MutableScatterMap.MutableMapWrapper.values.1.iterator.1.iterator.1(l00, null));
        this.c = -1;
    }

    @Override
    public boolean hasNext() {
        return this.b.hasNext();
    }

    @Override
    public Object next() {
        Object object0 = this.b.next();
        int v = ((Number)object0).intValue();
        this.c = v;
        return this.d.values[v];
    }

    @Override
    public void remove() {
        int v = this.c;
        if(v >= 0) {
            this.d.removeValueAt(v);
            this.c = -1;
        }
    }
}

