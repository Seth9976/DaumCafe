package ac;

import androidx.lifecycle.V;

public final class a extends V {
    public static final int $stable = 8;
    public final Object b;

    public a(Object object0) {
        super();
        this.b = object0;
    }

    @Override  // androidx.lifecycle.S
    public Object getValue() {
        Object object0 = super.getValue();
        return object0 == null ? this.b : object0;
    }
}

