package kotlin.reflect.jvm.internal;

import M7.e;
import java.lang.reflect.Method;
import java.util.Comparator;

public final class i implements Comparator {
    public i() {
        super();
    }

    @Override
    public final int compare(Object object0, Object object1) {
        return e.compareValues(((Method)object0).getName(), ((Method)object1).getName());
    }
}

