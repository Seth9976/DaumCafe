package kotlin.collections;

import java.util.Collection;
import java.util.Set;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class r {
    public r(s s0) {
        super();
    }

    public final boolean setEquals$kotlin_stdlib(Set set0, Set set1) {
        A.checkNotNullParameter(set0, "c");
        A.checkNotNullParameter(set1, "other");
        return set0.size() == set1.size() ? set0.containsAll(set1) : false;
    }

    public final int unorderedHashCode$kotlin_stdlib(Collection collection0) {
        A.checkNotNullParameter(collection0, "c");
        int v = 0;
        for(Object object0: collection0) {
            v += (object0 == null ? 0 : object0.hashCode());
        }
        return v;
    }
}

