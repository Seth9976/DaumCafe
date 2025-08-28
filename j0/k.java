package j0;

import java.util.Comparator;

public final class k implements Comparator {
    public int compare(n n0, n n1) {
        return n0.id - n1.id;
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((n)object0), ((n)object1));
    }
}

