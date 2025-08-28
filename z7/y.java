package Z7;

import kotlin.jvm.internal.A;

public abstract class y {
    public static boolean contains(z z0, Comparable comparable0) {
        A.checkNotNullParameter(comparable0, "value");
        return comparable0.compareTo(z0.getStart()) >= 0 && comparable0.compareTo(z0.getEndExclusive()) < 0;
    }

    public static boolean isEmpty(z z0) {
        return z0.getStart().compareTo(z0.getEndExclusive()) >= 0;
    }
}

