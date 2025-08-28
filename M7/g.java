package M7;

import java.util.Comparator;
import kotlin.jvm.internal.A;

public final class g implements Comparator {
    public static final g INSTANCE;

    static {
        g.INSTANCE = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public int compare(Comparable comparable0, Comparable comparable1) {
        A.checkNotNullParameter(comparable0, "a");
        A.checkNotNullParameter(comparable1, "b");
        return comparable0.compareTo(comparable1);
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((Comparable)object0), ((Comparable)object1));
    }

    @Override
    public final Comparator reversed() {
        return h.INSTANCE;
    }
}

