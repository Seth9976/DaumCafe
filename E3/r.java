package e3;

import com.google.android.datatransport.cct.internal.QosTier;
import java.util.List;

public final class r extends B {
    public final long a;
    public final long b;
    public final x c;
    public final Integer d;
    public final String e;
    public final List f;
    public final QosTier g;

    public r(long v, long v1, x x0, Integer integer0, String s, List list0, QosTier qosTier0) {
        super();
        this.a = v;
        this.b = v1;
        this.c = x0;
        this.d = integer0;
        this.e = s;
        this.f = list0;
        this.g = qosTier0;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof B) {
            long v = ((B)object0).getRequestTimeMs();
            if(this.a == v) {
                long v1 = ((B)object0).getRequestUptimeMs();
                if(this.b == v1) {
                    x x0 = this.c;
                    if(x0 != null) {
                        if(x0.equals(((B)object0).getClientInfo())) {
                        label_12:
                            Integer integer0 = this.d;
                            if(integer0 != null) {
                                if(integer0.equals(((B)object0).getLogSource())) {
                                label_17:
                                    String s = this.e;
                                    if(s != null) {
                                        if(s.equals(((B)object0).getLogSourceName())) {
                                        label_22:
                                            List list0 = this.f;
                                            if(list0 == null) {
                                                if(((B)object0).getLogEvents() == null) {
                                                    return this.g == null ? ((B)object0).getQosTier() == null : this.g.equals(((B)object0).getQosTier());
                                                }
                                            }
                                            else if(list0.equals(((B)object0).getLogEvents())) {
                                                return this.g == null ? ((B)object0).getQosTier() == null : this.g.equals(((B)object0).getQosTier());
                                            }
                                        }
                                    }
                                    else if(((B)object0).getLogSourceName() == null) {
                                        goto label_22;
                                    }
                                }
                            }
                            else if(((B)object0).getLogSource() == null) {
                                goto label_17;
                            }
                        }
                    }
                    else if(((B)object0).getClientInfo() == null) {
                        goto label_12;
                    }
                }
            }
            return false;
        }
        return false;
    }

    @Override  // e3.B
    public x getClientInfo() {
        return this.c;
    }

    @Override  // e3.B
    public List getLogEvents() {
        return this.f;
    }

    @Override  // e3.B
    public Integer getLogSource() {
        return this.d;
    }

    @Override  // e3.B
    public String getLogSourceName() {
        return this.e;
    }

    @Override  // e3.B
    public QosTier getQosTier() {
        return this.g;
    }

    @Override  // e3.B
    public long getRequestTimeMs() {
        return this.a;
    }

    @Override  // e3.B
    public long getRequestUptimeMs() {
        return this.b;
    }

    @Override
    public int hashCode() {
        int v = ((((int)(this.a ^ this.a >>> 0x20)) ^ 1000003) * 1000003 ^ ((int)(this.b >>> 0x20 ^ this.b))) * 1000003;
        int v1 = 0;
        int v2 = this.c == null ? 0 : this.c.hashCode();
        int v3 = this.d == null ? 0 : this.d.hashCode();
        int v4 = this.e == null ? 0 : this.e.hashCode();
        int v5 = this.f == null ? 0 : this.f.hashCode();
        QosTier qosTier0 = this.g;
        if(qosTier0 != null) {
            v1 = qosTier0.hashCode();
        }
        return ((((v ^ v2) * 1000003 ^ v3) * 1000003 ^ v4) * 1000003 ^ v5) * 1000003 ^ v1;
    }

    @Override
    public String toString() {
        return "LogRequest{requestTimeMs=" + this.a + ", requestUptimeMs=" + this.b + ", clientInfo=" + this.c + ", logSource=" + this.d + ", logSourceName=" + this.e + ", logEvents=" + this.f + ", qosTier=" + this.g + "}";
    }
}

