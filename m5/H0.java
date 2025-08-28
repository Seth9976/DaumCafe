package M5;

import B.e;

public final class h0 extends f1 {
    public final String a;
    public final String b;
    public final long c;

    public h0(String s, String s1, long v) {
        super();
        this.a = s;
        this.b = s1;
        this.c = v;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof f1) {
            String s = ((f1)object0).getName();
            if(this.a.equals(s)) {
                String s1 = ((f1)object0).getCode();
                if(this.b.equals(s1)) {
                    long v = ((f1)object0).getAddress();
                    return this.c == v;
                }
            }
            return false;
        }
        return false;
    }

    @Override  // M5.f1
    public long getAddress() {
        return this.c;
    }

    @Override  // M5.f1
    public String getCode() {
        return this.b;
    }

    @Override  // M5.f1
    public String getName() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003 ^ this.b.hashCode()) * 1000003 ^ ((int)(this.c >>> 0x20 ^ this.c));
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Signal{name=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", code=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", address=");
        return e.n(this.c, "}", stringBuilder0);
    }
}

