package kotlin.sequences;

import V7.a;
import java.util.Iterator;

public final class d implements a, Iterator {
    public final Iterator b;
    public int c;

    public d(e e0) {
        super();
        this.b = e.access$getSequence$p(e0).iterator();
        this.c = e.access$getCount$p(e0);
    }

    public final Iterator getIterator() {
        return this.b;
    }

    public final int getLeft() {
        return this.c;
    }

    @Override
    public boolean hasNext() {
        Iterator iterator0;
        while(true) {
            iterator0 = this.b;
            if(this.c <= 0 || !iterator0.hasNext()) {
                break;
            }
            iterator0.next();
            --this.c;
        }
        return iterator0.hasNext();
    }

    @Override
    public Object next() {
        Iterator iterator0;
        while(true) {
            iterator0 = this.b;
            if(this.c <= 0 || !iterator0.hasNext()) {
                break;
            }
            iterator0.next();
            --this.c;
        }
        return iterator0.next();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setLeft(int v) {
        this.c = v;
    }
}

