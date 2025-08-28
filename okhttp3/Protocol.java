package okhttp3;

import kotlin.Metadata;
import kotlin.f;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000E\n\u0002\b\u000F\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000F\u0010\u0006\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lokhttp3/Protocol;", "", "", "protocol", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "Companion", "okhttp3/u0", "HTTP_1_0", "HTTP_1_1", "SPDY_3", "HTTP_2", "H2_PRIOR_KNOWLEDGE", "QUIC", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class Protocol extends Enum {
    private static final Protocol[] $VALUES;
    public static final u0 Companion;
    public static final enum Protocol H2_PRIOR_KNOWLEDGE;
    public static final enum Protocol HTTP_1_0;
    public static final enum Protocol HTTP_1_1;
    public static final enum Protocol HTTP_2;
    public static final enum Protocol QUIC;
    @f
    public static final enum Protocol SPDY_3;
    private final String protocol;

    private static final Protocol[] $values() [...] // Inlined contents

    static {
        Protocol.HTTP_1_0 = new Protocol("HTTP_1_0", 0, "http/1.0");
        Protocol.HTTP_1_1 = new Protocol("HTTP_1_1", 1, "http/1.1");
        Protocol.SPDY_3 = new Protocol("SPDY_3", 2, "spdy/3.1");
        Protocol.HTTP_2 = new Protocol("HTTP_2", 3, "h2");
        Protocol.H2_PRIOR_KNOWLEDGE = new Protocol("H2_PRIOR_KNOWLEDGE", 4, "h2_prior_knowledge");
        Protocol.QUIC = new Protocol("QUIC", 5, "quic");
        Protocol.$VALUES = new Protocol[]{Protocol.HTTP_1_0, Protocol.HTTP_1_1, Protocol.SPDY_3, Protocol.HTTP_2, Protocol.H2_PRIOR_KNOWLEDGE, Protocol.QUIC};
        Protocol.Companion = new u0(null);
    }

    private Protocol(String s, int v, String s1) {
        super(s, v);
        this.protocol = s1;
    }

    public static final Protocol get(String s) {
        return Protocol.Companion.get(s);
    }

    @Override
    public String toString() {
        return this.protocol;
    }

    public static Protocol valueOf(String s) {
        return (Protocol)Enum.valueOf(Protocol.class, s);
    }

    public static Protocol[] values() {
        return (Protocol[])Protocol.$VALUES.clone();
    }
}

