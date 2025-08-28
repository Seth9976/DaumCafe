package kotlin.reflect.jvm.internal.impl.util;

import java.util.Iterator;
import kotlin.jvm.internal.A;

public final class z extends d {
    public final Object b;
    public final int c;

    public z(Object object0, int v) {
        A.checkNotNullParameter(object0, "value");
        super(null);
        this.b = object0;
        this.c = v;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.util.d
    public Object get(int v) {
        return v == this.c ? this.b : null;
    }

    public final int getIndex() {
        return this.c;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.util.d
    public int getSize() {
        return 1;
    }

    public final Object getValue() {
        return this.b;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.util.d
    public Iterator iterator() {
        return new y(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.util.d
    public void set(int v, Object object0) {
        A.checkNotNullParameter(object0, "value");
        throw new IllegalStateException();
    }
}

