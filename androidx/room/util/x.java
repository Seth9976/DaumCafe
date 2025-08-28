package androidx.room.util;

import M7.e;
import java.util.Comparator;

public final class x implements Comparator {
    public x() {
        super();
    }

    @Override
    public final int compare(Object object0, Object object1) {
        return e.compareValues(((r)object0).name, ((r)object1).name);
    }
}

