package m0;

import java.util.Comparator;

public final class j implements Comparator {
    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((n)object0), ((n)object1));
    }

    public int compare(n n0, n n1) {
        return Integer.compare(n0.a, n1.a);
    }
}

