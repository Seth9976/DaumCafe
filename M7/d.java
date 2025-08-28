package M7;

import U7.l;
import java.util.Comparator;

public final class d implements Comparator {
    public final l b;

    public d(l l0) {
        this.b = l0;
        super();
    }

    @Override
    public final int compare(Object object0, Object object1) {
        return e.compareValues(((Comparable)this.b.invoke(object1)), ((Comparable)this.b.invoke(object0)));
    }
}

