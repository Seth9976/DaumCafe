package t;

import java.util.Iterator;
import java.util.Map.Entry;

public final class d extends f implements Iterator {
    public c b;
    public boolean c;
    public final g d;

    public d(g g0) {
        this.d = g0;
        super();
        this.c = true;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean hasNext() {
        return this.c ? this.d.b != null : this.b != null && this.b.d != null;
    }

    @Override
    public Object next() {
        return this.next();
    }

    public Map.Entry next() {
        if(this.c) {
            this.c = false;
            this.b = this.d.b;
            return this.b;
        }
        this.b = this.b == null ? null : this.b.d;
        return this.b;
    }

    @Override  // t.f
    public final void supportRemove(c c0) {
        c c1 = this.b;
        if(c0 == c1) {
            this.b = c1.e;
            this.c = c1.e == null;
        }
    }
}

