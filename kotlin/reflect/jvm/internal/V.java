package kotlin.reflect.jvm.internal;

import U7.p;
import java.util.Comparator;
import kotlin.jvm.internal.A;

public final class v implements Comparator {
    public final p b;

    public v(p p0) {
        super();
        this.b = p0;
    }

    @Override
    public int compare(Object object0, Object object1) {
        A.checkNotNullParameter(this.b, "$tmp0");
        return ((Number)this.b.invoke(object0, object1)).intValue();
    }
}

