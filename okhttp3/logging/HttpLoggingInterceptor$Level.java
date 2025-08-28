package okhttp3.logging;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"okhttp3/logging/HttpLoggingInterceptor$Level", "", "Lokhttp3/logging/HttpLoggingInterceptor$Level;", "<init>", "(Ljava/lang/String;I)V", "NONE", "BASIC", "HEADERS", "BODY", "okhttp-logging-interceptor"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class HttpLoggingInterceptor.Level extends Enum {
    private static final HttpLoggingInterceptor.Level[] $VALUES;
    public static final enum HttpLoggingInterceptor.Level BASIC;
    public static final enum HttpLoggingInterceptor.Level BODY;
    public static final enum HttpLoggingInterceptor.Level HEADERS;
    public static final enum HttpLoggingInterceptor.Level NONE;

    private static final HttpLoggingInterceptor.Level[] $values() [...] // Inlined contents

    static {
        HttpLoggingInterceptor.Level.NONE = new HttpLoggingInterceptor.Level("NONE", 0);
        HttpLoggingInterceptor.Level.BASIC = new HttpLoggingInterceptor.Level("BASIC", 1);
        HttpLoggingInterceptor.Level.HEADERS = new HttpLoggingInterceptor.Level("HEADERS", 2);
        HttpLoggingInterceptor.Level.BODY = new HttpLoggingInterceptor.Level("BODY", 3);
        HttpLoggingInterceptor.Level.$VALUES = new HttpLoggingInterceptor.Level[]{HttpLoggingInterceptor.Level.NONE, HttpLoggingInterceptor.Level.BASIC, HttpLoggingInterceptor.Level.HEADERS, HttpLoggingInterceptor.Level.BODY};
    }

    private HttpLoggingInterceptor.Level(String s, int v) {
        super(s, v);
    }

    public static HttpLoggingInterceptor.Level valueOf(String s) {
        return (HttpLoggingInterceptor.Level)Enum.valueOf(HttpLoggingInterceptor.Level.class, s);
    }

    public static HttpLoggingInterceptor.Level[] values() {
        return (HttpLoggingInterceptor.Level[])HttpLoggingInterceptor.Level.$VALUES.clone();
    }
}

