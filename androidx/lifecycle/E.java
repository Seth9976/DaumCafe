package androidx.lifecycle;

import java.lang.reflect.Method;

public final class e {
    public final int a;
    public final Method b;

    public e(int v, Method method0) {
        super();
        this.a = v;
        this.b = method0;
        method0.setAccessible(true);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof e ? this.a == ((e)object0).a && this.b.getName().equals(((e)object0).b.getName()) : false;
    }

    @Override
    public int hashCode() {
        return this.b.getName().hashCode() + this.a * 0x1F;
    }
}

