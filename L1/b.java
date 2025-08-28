package L1;

import java.util.Comparator;

public final class b implements Comparator {
    public int compare(g g0, g g1) {
        return g0.b - g1.b;
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((g)object0), ((g)object1));
    }
}

