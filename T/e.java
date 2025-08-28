package t;

import java.util.Iterator;
import java.util.Map.Entry;

public abstract class e extends f implements Iterator {
    public c b;
    public c c;

    public abstract c a(c arg1);

    public abstract c b(c arg1);

    @Override
    public boolean hasNext() {
        return this.c != null;
    }

    @Override
    public Object next() {
        return this.next();
    }

    public Map.Entry next() {
        Map.Entry map$Entry0 = this.c;
        this.c = map$Entry0 == this.b || this.b == null ? null : this.b(((c)map$Entry0));
        return map$Entry0;
    }

    @Override  // t.f
    public void supportRemove(c c0) {
        c c1 = null;
        if(this.b == c0 && c0 == this.c) {
            this.c = null;
            this.b = null;
        }
        c c2 = this.b;
        if(c2 == c0) {
            this.b = this.a(c2);
        }
        c c3 = this.c;
        if(c3 == c0) {
            if(c3 != this.b && this.b != null) {
                c1 = this.b(c3);
            }
            this.c = c1;
        }
    }
}

