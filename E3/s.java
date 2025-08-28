package e3;

import B.e;

public final class s extends C {
    public final long a;

    public s(long v) {
        super();
        this.a = v;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof C) {
            long v = ((C)object0).getNextRequestWaitMillis();
            return this.a == v;
        }
        return false;
    }

    @Override  // e3.C
    public long getNextRequestWaitMillis() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return ((int)(this.a >>> 0x20 ^ this.a)) ^ 1000003;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("LogResponse{nextRequestWaitMillis=");
        return e.n(this.a, "}", stringBuilder0);
    }
}

