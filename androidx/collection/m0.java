package androidx.collection;

import V7.c;
import java.util.Iterator;
import kotlin.sequences.x;

public final class m0 implements c, Iterator {
    public int b;
    public final Iterator c;
    public final o0 d;

    public m0(o0 o00) {
        super();
        this.d = o00;
        this.b = -1;
        this.c = x.iterator(new MutableScatterSet.MutableSetWrapper.iterator.1.iterator.1(o00, this, null));
    }

    public final int getCurrent() {
        return this.b;
    }

    public final Iterator getIterator() {
        return this.c;
    }

    @Override
    public boolean hasNext() {
        return this.c.hasNext();
    }

    @Override
    public Object next() {
        return this.c.next();
    }

    @Override
    public void remove() {
        int v = this.b;
        if(v != -1) {
            this.d.removeElementAt(v);
            this.b = -1;
        }
    }

    public final void setCurrent(int v) {
        this.b = v;
    }
}

