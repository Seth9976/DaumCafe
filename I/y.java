package I;

import java.util.Map.Entry;

public final class y extends x {
    public static final int $stable;

    public y() {
        super();
    }

    @Override
    public Object next() {
        return this.next();
    }

    public Map.Entry next() {
        this.hasNextKey();
        int v = this.d;
        this.d = v + 2;
        return new b(this.b[v], this.b[v + 1]);
    }
}

