package kotlin.sequences;

import V7.a;
import java.util.Iterator;

public final class g implements a, Iterator {
    public final Iterator b;
    public int c;
    public Object d;
    public final h e;

    public g(h h0) {
        super();
        this.e = h0;
        this.b = h.access$getSequence$p(h0).iterator();
        this.c = -1;
    }

    public final void a() {
        while(true) {
            Iterator iterator0 = this.b;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object0 = iterator0.next();
            if(!((Boolean)h.access$getPredicate$p(this.e).invoke(object0)).booleanValue()) {
                this.d = object0;
                this.c = 1;
                return;
            }
        }
        this.c = 0;
    }

    public final int getDropState() {
        return this.c;
    }

    public final Iterator getIterator() {
        return this.b;
    }

    public final Object getNextItem() {
        return this.d;
    }

    @Override
    public boolean hasNext() {
        if(this.c == -1) {
            this.a();
        }
        return this.c == 1 || this.b.hasNext();
    }

    @Override
    public Object next() {
        if(this.c == -1) {
            this.a();
        }
        if(this.c == 1) {
            Object object0 = this.d;
            this.d = null;
            this.c = 0;
            return object0;
        }
        return this.b.next();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setDropState(int v) {
        this.c = v;
    }

    public final void setNextItem(Object object0) {
        this.d = object0;
    }
}

