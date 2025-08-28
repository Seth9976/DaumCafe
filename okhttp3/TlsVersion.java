package okhttp3;

import kotlin.Metadata;
import kotlin.f;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000E\n\u0002\b\u000E\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000F\u0010\u0003\u001A\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001A\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\b\u001A\u0004\b\u0003\u0010\u0007j\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000F¨\u0006\u0010"}, d2 = {"Lokhttp3/TlsVersion;", "", "", "javaName", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "-deprecated_javaName", "()Ljava/lang/String;", "Ljava/lang/String;", "Companion", "okhttp3/J0", "TLS_1_3", "TLS_1_2", "TLS_1_1", "TLS_1_0", "SSL_3_0", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class TlsVersion extends Enum {
    private static final TlsVersion[] $VALUES;
    public static final J0 Companion;
    public static final enum TlsVersion SSL_3_0;
    public static final enum TlsVersion TLS_1_0;
    public static final enum TlsVersion TLS_1_1;
    public static final enum TlsVersion TLS_1_2;
    public static final enum TlsVersion TLS_1_3;
    private final String javaName;

    private static final TlsVersion[] $values() [...] // Inlined contents

    @f
    public final String -deprecated_javaName() {
        return this.javaName;
    }

    static {
        TlsVersion.TLS_1_3 = new TlsVersion("TLS_1_3", 0, "TLSv1.3");
        TlsVersion.TLS_1_2 = new TlsVersion("TLS_1_2", 1, "TLSv1.2");
        TlsVersion.TLS_1_1 = new TlsVersion("TLS_1_1", 2, "TLSv1.1");
        TlsVersion.TLS_1_0 = new TlsVersion("TLS_1_0", 3, "TLSv1");
        TlsVersion.SSL_3_0 = new TlsVersion("SSL_3_0", 4, "SSLv3");
        TlsVersion.$VALUES = new TlsVersion[]{TlsVersion.TLS_1_3, TlsVersion.TLS_1_2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0, TlsVersion.SSL_3_0};
        TlsVersion.Companion = new J0(null);
    }

    private TlsVersion(String s, int v, String s1) {
        super(s, v);
        this.javaName = s1;
    }

    public static final TlsVersion forJavaName(String s) {
        return TlsVersion.Companion.forJavaName(s);
    }

    public final String javaName() {
        return this.javaName;
    }

    public static TlsVersion valueOf(String s) {
        return (TlsVersion)Enum.valueOf(TlsVersion.class, s);
    }

    public static TlsVersion[] values() {
        return (TlsVersion[])TlsVersion.$VALUES.clone();
    }
}

