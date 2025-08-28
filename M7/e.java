package M7;

import U7.l;
import java.util.Comparator;
import kotlin.jvm.internal.A;

public class e {
    public e() {
        super();
    }

    public static Comparator compareBy(l[] arr_l) {
        A.checkNotNullParameter(arr_l, "selectors");
        if(arr_l.length <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        return new I3.e(arr_l, 1);
    }

    public static int compareValues(Comparable comparable0, Comparable comparable1) {
        if(comparable0 == comparable1) {
            return 0;
        }
        if(comparable0 == null) {
            return -1;
        }
        return comparable1 == null ? 1 : comparable0.compareTo(comparable1);
    }

    public static final int compareValuesBy(Object object0, Object object1, l[] arr_l) {
        A.checkNotNullParameter(arr_l, "selectors");
        if(arr_l.length <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        for(int v = 0; v < arr_l.length; ++v) {
            l l0 = arr_l[v];
            int v1 = e.compareValues(((Comparable)l0.invoke(object0)), ((Comparable)l0.invoke(object1)));
            if(v1 != 0) {
                return v1;
            }
        }
        return 0;
    }

    public static Comparator naturalOrder() {
        A.checkNotNull(g.INSTANCE, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.naturalOrder>");
        return g.INSTANCE;
    }

    public static final Comparator nullsFirst(Comparator comparator0) {
        A.checkNotNullParameter(comparator0, "comparator");
        return new a(comparator0, 1);
    }

    public static final Comparator nullsLast(Comparator comparator0) {
        A.checkNotNullParameter(comparator0, "comparator");
        return new a(comparator0, 0);
    }

    public static Comparator reverseOrder() {
        A.checkNotNull(h.INSTANCE, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.reverseOrder>");
        return h.INSTANCE;
    }

    public static final Comparator reversed(Comparator comparator0) {
        A.checkNotNullParameter(comparator0, "<this>");
        if(comparator0 instanceof i) {
            return ((i)comparator0).getComparator();
        }
        g g0 = g.INSTANCE;
        if(A.areEqual(comparator0, g0)) {
            A.checkNotNull(h.INSTANCE, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.reversed>");
            return h.INSTANCE;
        }
        if(A.areEqual(comparator0, h.INSTANCE)) {
            A.checkNotNull(g0, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.reversed>");
            return g0;
        }
        return new i(comparator0);
    }

    public static final Comparator then(Comparator comparator0, Comparator comparator1) {
        A.checkNotNullParameter(comparator0, "<this>");
        A.checkNotNullParameter(comparator1, "comparator");
        return new b(comparator0, comparator1, 1);
    }

    public static final Comparator thenDescending(Comparator comparator0, Comparator comparator1) {
        A.checkNotNullParameter(comparator0, "<this>");
        A.checkNotNullParameter(comparator1, "comparator");
        return new b(comparator0, comparator1, 0);
    }
}

