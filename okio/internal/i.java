package okio.internal;

import M7.e;
import java.util.Comparator;

public final class i implements Comparator {
    public i() {
        super();
    }

    @Override
    public final int compare(Object object0, Object object1) {
        return e.compareValues(((h)object0).getCanonicalPath(), ((h)object1).getCanonicalPath());
    }
}

