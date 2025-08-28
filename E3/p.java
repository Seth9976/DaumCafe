package e3;

import java.util.Arrays;

public final class p extends z {
    public final long a;
    public final Integer b;
    public final long c;
    public final byte[] d;
    public final String e;
    public final long f;
    public final E g;

    public p(long v, Integer integer0, long v1, byte[] arr_b, String s, long v2, E e0) {
        super();
        this.a = v;
        this.b = integer0;
        this.c = v1;
        this.d = arr_b;
        this.e = s;
        this.f = v2;
        this.g = e0;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof z) {
            long v = ((z)object0).getEventTimeMs();
            if(this.a == v) {
                Integer integer0 = this.b;
                if(integer0 != null) {
                    if(integer0.equals(((z)object0).getEventCode())) {
                    label_10:
                        long v1 = ((z)object0).getEventUptimeMs();
                        if(this.c == v1) {
                            byte[] arr_b = ((z)object0) instanceof p ? ((p)(((z)object0))).d : ((z)object0).getSourceExtension();
                            if(Arrays.equals(this.d, arr_b)) {
                                String s = this.e;
                                if(s != null) {
                                    if(s.equals(((z)object0).getSourceExtensionJsonProto3())) {
                                    label_19:
                                        long v2 = ((z)object0).getTimezoneOffsetSeconds();
                                        if(this.f == v2) {
                                            return this.g == null ? ((z)object0).getNetworkConnectionInfo() == null : this.g.equals(((z)object0).getNetworkConnectionInfo());
                                        }
                                    }
                                }
                                else if(((z)object0).getSourceExtensionJsonProto3() == null) {
                                    goto label_19;
                                }
                            }
                        }
                    }
                }
                else if(((z)object0).getEventCode() == null) {
                    goto label_10;
                }
            }
            return false;
        }
        return false;
    }

    @Override  // e3.z
    public Integer getEventCode() {
        return this.b;
    }

    @Override  // e3.z
    public long getEventTimeMs() {
        return this.a;
    }

    @Override  // e3.z
    public long getEventUptimeMs() {
        return this.c;
    }

    @Override  // e3.z
    public E getNetworkConnectionInfo() {
        return this.g;
    }

    @Override  // e3.z
    public byte[] getSourceExtension() {
        return this.d;
    }

    @Override  // e3.z
    public String getSourceExtensionJsonProto3() {
        return this.e;
    }

    @Override  // e3.z
    public long getTimezoneOffsetSeconds() {
        return this.f;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = Arrays.hashCode(this.d);
        int v2 = ((((((((int)(this.a ^ this.a >>> 0x20)) ^ 1000003) * 1000003 ^ (this.b == null ? 0 : this.b.hashCode())) * 1000003 ^ ((int)(this.c ^ this.c >>> 0x20))) * 1000003 ^ v1) * 1000003 ^ (this.e == null ? 0 : this.e.hashCode())) * 1000003 ^ ((int)(this.f ^ this.f >>> 0x20))) * 1000003;
        E e0 = this.g;
        if(e0 != null) {
            v = e0.hashCode();
        }
        return v2 ^ v;
    }

    @Override
    public String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", eventUptimeMs=" + this.c + ", sourceExtension=" + Arrays.toString(this.d) + ", sourceExtensionJsonProto3=" + this.e + ", timezoneOffsetSeconds=" + this.f + ", networkConnectionInfo=" + this.g + "}";
    }
}

