package A5;

import B.e;

public final class a extends q {
    public final long a;
    public final long b;
    public final long c;

    public a(long v, long v1, long v2) {
        super();
        this.a = v;
        this.b = v1;
        this.c = v2;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof q) {
            long v = ((q)object0).getEpochMillis();
            if(this.a == v) {
                long v1 = ((q)object0).getElapsedRealtime();
                if(this.b == v1) {
                    long v2 = ((q)object0).getUptimeMillis();
                    return this.c == v2;
                }
            }
            return false;
        }
        return false;
    }

    @Override  // A5.q
    public long getElapsedRealtime() {
        return this.b;
    }

    @Override  // A5.q
    public long getEpochMillis() {
        return this.a;
    }

    @Override  // A5.q
    public long getUptimeMillis() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return ((((int)(this.a ^ this.a >>> 0x20)) ^ 1000003) * 1000003 ^ ((int)(this.b ^ this.b >>> 0x20))) * 1000003 ^ ((int)(this.c >>> 0x20 ^ this.c));
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("StartupTime{epochMillis=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", elapsedRealtime=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", uptimeMillis=");
        return e.n(this.c, "}", stringBuilder0);
    }
}

