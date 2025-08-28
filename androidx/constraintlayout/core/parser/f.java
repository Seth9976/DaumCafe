package androidx.constraintlayout.core.parser;

import java.util.Iterator;

public final class f implements Iterator {
    public g b;
    public int c;

    @Override
    public boolean hasNext() {
        return this.c < this.b.size();
    }

    public d next() {
        d d0 = (d)this.b.g.get(this.c);
        ++this.c;
        return d0;
    }

    @Override
    public Object next() {
        return this.next();
    }
}

