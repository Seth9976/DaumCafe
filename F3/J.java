package f3;

import java.util.HashMap;
import java.util.Map;

public final class j extends u {
    public final String a;
    public final Integer b;
    public final s c;
    public final long d;
    public final long e;
    public final HashMap f;

    public j(String s, Integer integer0, s s1, long v, long v1, HashMap hashMap0) {
        super();
        this.a = s;
        this.b = integer0;
        this.c = s1;
        this.d = v;
        this.e = v1;
        this.f = hashMap0;
    }

    @Override  // f3.u
    public final Map a() {
        return this.f;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof u) {
            String s = ((u)object0).getTransportName();
            if(this.a.equals(s)) {
                Integer integer0 = this.b;
                if(integer0 != null) {
                    if(integer0.equals(((u)object0).getCode())) {
                    label_10:
                        s s1 = ((u)object0).getEncodedPayload();
                        if(this.c.equals(s1)) {
                            long v = ((u)object0).getEventMillis();
                            if(this.d == v) {
                                long v1 = ((u)object0).getUptimeMillis();
                                if(this.e == v1) {
                                    Map map0 = ((u)object0).a();
                                    return this.f.equals(map0);
                                }
                            }
                        }
                    }
                }
                else if(((u)object0).getCode() == null) {
                    goto label_10;
                }
            }
            return false;
        }
        return false;
    }

    @Override  // f3.u
    public Integer getCode() {
        return this.b;
    }

    @Override  // f3.u
    public s getEncodedPayload() {
        return this.c;
    }

    @Override  // f3.u
    public long getEventMillis() {
        return this.d;
    }

    @Override  // f3.u
    public String getTransportName() {
        return this.a;
    }

    @Override  // f3.u
    public long getUptimeMillis() {
        return this.e;
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        return this.b == null ? ((((v ^ 1000003) * 0xD5009D89 ^ this.c.hashCode()) * 1000003 ^ ((int)(this.d ^ this.d >>> 0x20))) * 1000003 ^ ((int)(this.e ^ this.e >>> 0x20))) * 1000003 ^ this.f.hashCode() : (((((v ^ 1000003) * 1000003 ^ this.b.hashCode()) * 1000003 ^ this.c.hashCode()) * 1000003 ^ ((int)(this.d ^ this.d >>> 0x20))) * 1000003 ^ ((int)(this.e ^ this.e >>> 0x20))) * 1000003 ^ this.f.hashCode();
    }

    @Override
    public String toString() {
        return "EventInternal{transportName=" + this.a + ", code=" + this.b + ", encodedPayload=" + this.c + ", eventMillis=" + this.d + ", uptimeMillis=" + this.e + ", autoMetadata=" + this.f + "}";
    }
}

