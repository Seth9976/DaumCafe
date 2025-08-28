package m3;

import java.util.Set;

public final class d extends h {
    public final long a;
    public final long b;
    public final Set c;

    public d(long v, long v1, Set set0) {
        super();
        this.a = v;
        this.b = v1;
        this.c = set0;
    }

    @Override  // m3.h
    public final long a() {
        return this.a;
    }

    @Override  // m3.h
    public final Set b() {
        return this.c;
    }

    @Override  // m3.h
    public final long c() {
        return this.b;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof h) {
            long v = ((h)object0).a();
            if(this.a == v) {
                long v1 = ((h)object0).c();
                if(this.b == v1) {
                    Set set0 = ((h)object0).b();
                    return this.c.equals(set0);
                }
            }
            return false;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return ((((int)(this.a ^ this.a >>> 0x20)) ^ 1000003) * 1000003 ^ ((int)(this.b >>> 0x20 ^ this.b))) * 1000003 ^ this.c.hashCode();
    }

    @Override
    public String toString() {
        return "ConfigValue{delta=" + this.a + ", maxAllowedDelay=" + this.b + ", flags=" + this.c + "}";
    }
}

