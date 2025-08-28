package androidx.room.util;

import M7.e;
import java.util.Comparator;

public final class y implements Comparator {
    public y() {
        super();
    }

    @Override
    public final int compare(Object object0, Object object1) {
        return e.compareValues(((v)object0).name, ((v)object1).name);
    }
}

