package f3;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public abstract class u {
    public u() {
        super();
    }

    public abstract Map a();

    public static t builder() {
        t t0 = new i();  // 初始化器: Lf3/t;-><init>()V
        t0.f = new HashMap();
        return t0;
    }

    public final String get(String s) {
        String s1 = (String)this.a().get(s);
        return s1 == null ? "" : s1;
    }

    public abstract Integer getCode();

    public abstract s getEncodedPayload();

    public abstract long getEventMillis();

    public final int getInteger(String s) {
        String s1 = (String)this.a().get(s);
        return s1 == null ? 0 : ((int)Integer.valueOf(s1));
    }

    public final long getLong(String s) {
        String s1 = (String)this.a().get(s);
        return s1 == null ? 0L : ((long)Long.valueOf(s1));
    }

    public final Map getMetadata() {
        return Collections.unmodifiableMap(this.a());
    }

    public final String getOrDefault(String s, String s1) {
        String s2 = (String)this.a().get(s);
        return s2 == null ? s1 : s2;
    }

    @Deprecated
    public byte[] getPayload() {
        return this.getEncodedPayload().getBytes();
    }

    public abstract String getTransportName();

    public abstract long getUptimeMillis();

    public t toBuilder() {
        return new i().setTransportName(this.getTransportName()).setCode(this.getCode()).setEncodedPayload(this.getEncodedPayload()).setEventMillis(this.getEventMillis()).setUptimeMillis(this.getUptimeMillis()).b(new HashMap(this.a()));  // 初始化器: Lf3/t;-><init>()V
    }
}

