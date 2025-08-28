package i3;

import Y5.e;
import f3.y;
import java.io.OutputStream;
import java.util.List;

public final class b {
    public final l a;
    public final List b;
    public final d c;
    public final String d;
    public static final b e;

    static {
        b.e = new a().build();
    }

    public b(l l0, List list0, d d0, String s) {
        super();
        this.a = l0;
        this.b = list0;
        this.c = d0;
        this.d = s;
    }

    @e(tag = 4)
    public String getAppNamespace() {
        return this.d;
    }

    public static b getDefaultInstance() {
        return b.e;
    }

    public d getGlobalMetrics() {
        return this.c == null ? d.getDefaultInstance() : this.c;
    }

    @e(tag = 3)
    public d getGlobalMetricsInternal() {
        return this.c;
    }

    @e(tag = 2)
    public List getLogSourceMetricsList() {
        return this.b;
    }

    public l getWindow() {
        return this.a == null ? l.getDefaultInstance() : this.a;
    }

    @e(tag = 1)
    public l getWindowInternal() {
        return this.a;
    }

    public static a newBuilder() {
        return new a();
    }

    public byte[] toByteArray() {
        return y.encode(this);
    }

    public void writeTo(OutputStream outputStream0) {
        y.encode(this, outputStream0);
    }
}

