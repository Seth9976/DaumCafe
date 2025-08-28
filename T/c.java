package t;

import java.util.Map.Entry;

public final class c implements Map.Entry {
    public final Object b;
    public final Object c;
    public c d;
    public c e;

    public c(Object object0, Object object1) {
        super();
        this.b = object0;
        this.c = object1;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return object0 instanceof c ? this.b.equals(((c)object0).b) && this.c.equals(((c)object0).c) : false;
    }

    @Override
    public Object getKey() {
        return this.b;
    }

    @Override
    public Object getValue() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() ^ this.c.hashCode();
    }

    @Override
    public Object setValue(Object object0) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    @Override
    public String toString() {
        return this.b + "=" + this.c;
    }
}

