package d6;

import B.e;

public final class b extends j {
    public final String a;
    public final long b;
    public final long c;

    public b(String s, long v, long v1) {
        super();
        this.a = s;
        this.b = v;
        this.c = v1;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof j) {
            String s = ((j)object0).getToken();
            if(this.a.equals(s)) {
                long v = ((j)object0).getTokenExpirationTimestamp();
                if(this.b == v) {
                    long v1 = ((j)object0).getTokenCreationTimestamp();
                    return this.c == v1;
                }
            }
            return false;
        }
        return false;
    }

    @Override  // d6.j
    public String getToken() {
        return this.a;
    }

    @Override  // d6.j
    public long getTokenCreationTimestamp() {
        return this.c;
    }

    @Override  // d6.j
    public long getTokenExpirationTimestamp() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003 ^ ((int)(this.b ^ this.b >>> 0x20))) * 1000003 ^ ((int)(this.c ^ this.c >>> 0x20));
    }

    @Override  // d6.j
    public i toBuilder() {
        i i0 = new a();  // 初始化器: Ld6/i;-><init>()V
        i0.a = this.getToken();
        i0.b = this.getTokenExpirationTimestamp();
        i0.c = this.getTokenCreationTimestamp();
        return i0;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("InstallationTokenResult{token=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", tokenExpirationTimestamp=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", tokenCreationTimestamp=");
        return e.n(this.c, "}", stringBuilder0);
    }
}

