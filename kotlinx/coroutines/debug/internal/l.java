package kotlinx.coroutines.debug.internal;

import M7.e;
import java.util.Comparator;

public final class l implements Comparator {
    public l() {
        super();
    }

    @Override
    public final int compare(Object object0, Object object1) {
        return e.compareValues(((i)object0).info.sequenceNumber, ((i)object1).info.sequenceNumber);
    }
}

