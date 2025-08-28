package ac;

import androidx.lifecycle.X;

public final class b extends X {
    public static final int $stable = 8;
    public final Object a;

    public b(Object object0) {
        super();
        this.a = object0;
    }

    @Override  // androidx.lifecycle.S
    public Object getValue() {
        Object object0 = super.getValue();
        return object0 == null ? this.a : object0;
    }
}

