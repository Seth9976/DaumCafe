package kotlin.reflect.jvm.internal.impl.storage;

public final class u {
    public final Object a;
    public final boolean b;

    public u(Object object0, boolean z) {
        super();
        this.a = object0;
        this.b = z;
    }

    public static u fallThrough() {
        return new u(null, true);
    }

    public Object getValue() {
        return this.a;
    }

    public boolean isFallThrough() {
        return this.b;
    }

    // 去混淆评级： 低(20)
    @Override
    public String toString() {
        return this.isFallThrough() ? "FALL_THROUGH" : String.valueOf(this.a);
    }

    public static u value(Object object0) {
        return new u(object0, false);
    }
}

