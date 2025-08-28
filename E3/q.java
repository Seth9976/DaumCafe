package e3;

import com.google.android.datatransport.cct.internal.QosTier;
import java.util.List;

public final class q extends A {
    public Long a;
    public Long b;
    public x c;
    public Integer d;
    public String e;
    public List f;
    public QosTier g;

    @Override  // e3.A
    public final q a(Integer integer0) {
        this.d = integer0;
        return this;
    }

    @Override  // e3.A
    public final q b(String s) {
        this.e = s;
        return this;
    }

    @Override  // e3.A
    public B build() {
        String s = this.a == null ? " requestTimeMs" : "";
        if(this.b == null) {
            s = s + " requestUptimeMs";
        }
        if(!s.isEmpty()) {
            throw new IllegalStateException("Missing required properties:" + s);
        }
        return new r(((long)this.a), ((long)this.b), this.c, this.d, this.e, this.f, this.g);
    }

    @Override  // e3.A
    public A setClientInfo(x x0) {
        this.c = x0;
        return this;
    }

    @Override  // e3.A
    public A setLogEvents(List list0) {
        this.f = list0;
        return this;
    }

    @Override  // e3.A
    public A setQosTier(QosTier qosTier0) {
        this.g = qosTier0;
        return this;
    }

    @Override  // e3.A
    public A setRequestTimeMs(long v) {
        this.a = v;
        return this;
    }

    @Override  // e3.A
    public A setRequestUptimeMs(long v) {
        this.b = v;
        return this;
    }
}

