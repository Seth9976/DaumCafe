package androidx.compose.foundation.lazy.layout;

import M7.e;
import java.util.Comparator;

public final class z implements Comparator {
    public final N b;

    public z(N n0) {
        this.b = n0;
        super();
    }

    @Override
    public final int compare(Object object0, Object object1) {
        Object object2 = ((S)object0).getKey();
        Integer integer0 = this.b.getIndex(object2);
        Object object3 = ((S)object1).getKey();
        return e.compareValues(integer0, this.b.getIndex(object3));
    }
}

