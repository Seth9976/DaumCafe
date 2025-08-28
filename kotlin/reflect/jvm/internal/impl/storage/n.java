package kotlin.reflect.jvm.internal.impl.storage;

import U7.a;

public final class n {
    public final Object a;
    public final a b;

    public n(Object object0, a a0) {
        super();
        this.a = object0;
        this.b = a0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return n.class == class0 && this.a.equals(((n)object0).a);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }
}

