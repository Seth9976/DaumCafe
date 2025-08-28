package kotlin.io;

import V7.a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;

public final class v implements a, Iterator {
    public String b;
    public boolean c;
    public final w d;

    public v(w w0) {
        super();
        this.d = w0;
    }

    @Override
    public boolean hasNext() {
        if(this.b == null && !this.c) {
            String s = w.access$getReader$p(this.d).readLine();
            this.b = s;
            if(s == null) {
                this.c = true;
            }
        }
        return this.b != null;
    }

    @Override
    public Object next() {
        return this.next();
    }

    public String next() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        String s = this.b;
        this.b = null;
        A.checkNotNull(s);
        return s;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

