package kotlin.reflect.jvm.internal;

import M7.e;
import java.util.Comparator;
import kotlin.reflect.q;

public final class s implements Comparator {
    public s() {
        super();
    }

    @Override
    public final int compare(Object object0, Object object1) {
        return e.compareValues(((KParameterImpl)(((q)object0))).getName(), ((KParameterImpl)(((q)object1))).getName());
    }
}

