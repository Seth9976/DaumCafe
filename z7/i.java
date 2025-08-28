package Z7;

import kotlin.jvm.internal.A;

public abstract class i {
    public static boolean contains(j j0, Comparable comparable0) {
        A.checkNotNullParameter(comparable0, "value");
        return comparable0.compareTo(j0.getStart()) >= 0 && comparable0.compareTo(j0.getEndInclusive()) <= 0;
    }

    public static boolean isEmpty(j j0) {
        return j0.getStart().compareTo(j0.getEndInclusive()) > 0;
    }
}

