package androidx.collection;

import V7.c;
import java.util.Iterator;
import java.util.Map.Entry;
import kotlin.jvm.internal.A;
import kotlin.sequences.x;

public final class e0 implements c, Iterator {
    public Iterator b;
    public int c;
    public final l0 d;

    public e0(l0 l00) {
        super();
        this.d = l00;
        this.c = -1;
        this.b = x.iterator(new MutableScatterMap.MutableMapWrapper.entries.1.iterator.1.1(l00, this, null));
    }

    public final int getCurrent() {
        return this.c;
    }

    public final Iterator getIterator() {
        return this.b;
    }

    @Override
    public boolean hasNext() {
        return this.b.hasNext();
    }

    @Override
    public Object next() {
        return this.next();
    }

    public Map.Entry next() {
        return this.b.next();
    }

    @Override
    public void remove() {
        int v = this.c;
        if(v != -1) {
            this.d.removeValueAt(v);
            this.c = -1;
        }
    }

    public final void setCurrent(int v) {
        this.c = v;
    }

    public final void setIterator(Iterator iterator0) {
        A.checkNotNullParameter(iterator0, "<set-?>");
        this.b = iterator0;
    }
}

