package f3;

import java.util.HashMap;
import java.util.Map;

public abstract class t {
    public t() {
        super();
    }

    public abstract Map a();

    public final t addMetadata(String s, int v) {
        this.a().put(s, String.valueOf(v));
        return this;
    }

    public final t addMetadata(String s, long v) {
        this.a().put(s, String.valueOf(v));
        return this;
    }

    public final t addMetadata(String s, String s1) {
        this.a().put(s, s1);
        return this;
    }

    public abstract i b(HashMap arg1);

    public abstract u build();

    public abstract t setCode(Integer arg1);

    public abstract t setEncodedPayload(s arg1);

    public abstract t setEventMillis(long arg1);

    public abstract t setTransportName(String arg1);

    public abstract t setUptimeMillis(long arg1);
}

