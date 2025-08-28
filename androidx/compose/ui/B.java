package androidx.compose.ui;

import M7.e;
import java.lang.reflect.Field;
import java.util.Comparator;

public final class b implements Comparator {
    public b() {
        super();
    }

    @Override
    public final int compare(Object object0, Object object1) {
        return e.compareValues(((Field)object0).getName(), ((Field)object1).getName());
    }
}

