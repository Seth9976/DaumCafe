package kotlin.sequences;

import V7.a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;

public final class l implements a, Iterator {
    public final Iterator b;
    public Iterator c;
    public int d;
    public final m e;

    public l(m m0) {
        super();
        this.e = m0;
        this.b = m.access$getSequence$p(m0).iterator();
    }

    public final boolean a() {
        if(this.c != null && this.c.hasNext()) {
            this.d = 1;
            return true;
        }
        while(true) {
            Iterator iterator0 = this.b;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object0 = iterator0.next();
            Iterator iterator1 = (Iterator)m.access$getIterator$p(this.e).invoke(m.access$getTransformer$p(this.e).invoke(object0));
            if(iterator1.hasNext()) {
                this.c = iterator1;
                this.d = 1;
                return true;
            }
        }
        this.d = 2;
        this.c = null;
        return false;
    }

    public final Iterator getItemIterator() {
        return this.c;
    }

    public final Iterator getIterator() {
        return this.b;
    }

    public final int getState() {
        return this.d;
    }

    @Override
    public boolean hasNext() {
        int v = this.d;
        if(v == 1) {
            return true;
        }
        return v == 2 ? false : this.a();
    }

    @Override
    public Object next() {
        switch(this.d) {
            case 0: {
                if(!this.a()) {
                    throw new NoSuchElementException();
                }
                break;
            }
            case 2: {
                throw new NoSuchElementException();
            }
        }
        this.d = 0;
        Iterator iterator0 = this.c;
        A.checkNotNull(iterator0);
        return iterator0.next();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setItemIterator(Iterator iterator0) {
        this.c = iterator0;
    }

    public final void setState(int v) {
        this.d = v;
    }
}

