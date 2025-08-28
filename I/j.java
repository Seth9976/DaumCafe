package I;

import V7.c;
import java.util.Iterator;
import java.util.Map.Entry;

public final class j implements c, Iterator {
    public static final int $stable = 8;
    public final h b;

    public j(g g0) {
        super();
        x[] arr_x = new x[8];
        for(int v = 0; v < 8; ++v) {
            arr_x[v] = new B(this);
        }
        this.b = new h(g0, arr_x);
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
        return (Map.Entry)this.b.next();
    }

    @Override
    public void remove() {
        this.b.remove();
    }

    public final void setValue(Object object0, Object object1) {
        this.b.setValue(object0, object1);
    }
}

