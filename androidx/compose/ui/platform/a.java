package androidx.compose.ui.platform;

import U7.p;
import java.util.Comparator;

public final class A implements Comparator {
    public final p b;

    public A(p p0) {
        super();
        this.b = p0;
    }

    @Override
    public final int compare(Object object0, Object object1) {
        return ((Number)this.b.invoke(object0, object1)).intValue();
    }
}

