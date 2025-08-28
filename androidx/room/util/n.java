package androidx.room.util;

import M7.e;
import java.util.Comparator;
import java.util.Map.Entry;

public final class n implements Comparator {
    public n() {
        super();
    }

    @Override
    public final int compare(Object object0, Object object1) {
        return e.compareValues(((Integer)((Map.Entry)object0).getKey()), ((Integer)((Map.Entry)object1).getKey()));
    }
}

