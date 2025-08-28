package kotlin.sequences;

import V7.a;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class j implements a, Iterator {
    public final Iterator b;
    public int c;
    public Object d;
    public final k e;

    public j(k k0) {
        super();
        this.e = k0;
        this.b = k.access$getSequence$p(k0).iterator();
        this.c = -1;
    }

    public final void a() {
        while(true) {
            Iterator iterator0 = this.b;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object0 = iterator0.next();
            if(((Boolean)k.access$getPredicate$p(this.e).invoke(object0)).booleanValue() == k.access$getSendWhen$p(this.e)) {
                this.d = object0;
                this.c = 1;
                return;
            }
        }
        this.c = 0;
    }

    public final Iterator getIterator() {
        return this.b;
    }

    public final Object getNextItem() {
        return this.d;
    }

    public final int getNextState() {
        return this.c;
    }

    @Override
    public boolean hasNext() {
        if(this.c == -1) {
            this.a();
        }
        return this.c == 1;
    }

    @Override
    public Object next() {
        if(this.c == -1) {
            this.a();
        }
        if(this.c == 0) {
            throw new NoSuchElementException();
        }
        Object object0 = this.d;
        this.d = null;
        this.c = -1;
        return object0;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setNextItem(Object object0) {
        this.d = object0;
    }

    public final void setNextState(int v) {
        this.c = v;
    }
}

