package n3;

import f3.E;
import f3.u;

public final class b extends m {
    public final long a;
    public final E b;
    public final u c;

    public b(long v, E e0, u u0) {
        super();
        this.a = v;
        if(e0 == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.b = e0;
        if(u0 == null) {
            throw new NullPointerException("Null event");
        }
        this.c = u0;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof m) {
            long v = ((m)object0).getId();
            if(this.a == v) {
                E e0 = ((m)object0).getTransportContext();
                if(this.b.equals(e0)) {
                    u u0 = ((m)object0).getEvent();
                    return this.c.equals(u0);
                }
            }
            return false;
        }
        return false;
    }

    @Override  // n3.m
    public u getEvent() {
        return this.c;
    }

    @Override  // n3.m
    public long getId() {
        return this.a;
    }

    @Override  // n3.m
    public E getTransportContext() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return ((((int)(this.a >>> 0x20 ^ this.a)) ^ 1000003) * 1000003 ^ this.b.hashCode()) * 1000003 ^ this.c.hashCode();
    }

    @Override
    public String toString() {
        return "PersistedEvent{id=" + this.a + ", transportContext=" + this.b + ", event=" + this.c + "}";
    }
}

