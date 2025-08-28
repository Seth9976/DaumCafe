package M7;

import java.util.Comparator;
import kotlin.jvm.internal.A;

public final class i implements Comparator {
    public final Comparator b;

    public i(Comparator comparator0) {
        A.checkNotNullParameter(comparator0, "comparator");
        super();
        this.b = comparator0;
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.b.compare(object1, object0);
    }

    public final Comparator getComparator() {
        return this.b;
    }

    @Override
    public final Comparator reversed() {
        return this.b;
    }
}

