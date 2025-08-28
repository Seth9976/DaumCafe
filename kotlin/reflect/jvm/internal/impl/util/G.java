package kotlin.reflect.jvm.internal.impl.util;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;

public final class g extends d {
    public static final e Companion;
    public Object[] b;
    public int c;

    static {
        g.Companion = new e(null);
    }

    public g() {
        super(null);
        this.b = new Object[20];
        this.c = 0;
    }

    public static final Object[] access$getData$p(g g0) {
        return g0.b;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.util.d
    public Object get(int v) {
        return b0.getOrNull(this.b, v);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.util.d
    public int getSize() {
        return this.c;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.util.d
    public Iterator iterator() {
        return new f(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.util.d
    public void set(int v, Object object0) {
        A.checkNotNullParameter(object0, "value");
        Object[] arr_object = this.b;
        if(arr_object.length <= v) {
            Object[] arr_object1 = Arrays.copyOf(arr_object, arr_object.length * 2);
            A.checkNotNullExpressionValue(arr_object1, "copyOf(this, newSize)");
            this.b = arr_object1;
        }
        if(this.b[v] == null) {
            this.c = this.getSize() + 1;
        }
        this.b[v] = object0;
    }
}

