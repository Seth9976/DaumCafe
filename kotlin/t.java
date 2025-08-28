package kotlin;

import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

public abstract class t {
    public static final Pair to(Object object0, Object object1) {
        return new Pair(object0, object1);
    }

    public static final List toList(Pair pair0) {
        A.checkNotNullParameter(pair0, "<this>");
        return h0.listOf(new Object[]{pair0.getFirst(), pair0.getSecond()});
    }

    public static final List toList(Triple triple0) {
        A.checkNotNullParameter(triple0, "<this>");
        return h0.listOf(new Object[]{triple0.getFirst(), triple0.getSecond(), triple0.getThird()});
    }
}

