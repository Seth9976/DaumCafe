package ce;

import kotlin.jvm.internal.A;

public final class h {
    public static final h INSTANCE;

    static {
        h.INSTANCE = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    // 去混淆评级： 低(25)
    public final boolean invalidatesCache(String s) {
        A.checkNotNullParameter(s, "method");
        return A.areEqual(s, "POST") || A.areEqual(s, "PATCH") || A.areEqual(s, "PUT") || A.areEqual(s, "DELETE") || A.areEqual(s, "MOVE");
    }

    public static final boolean permitsRequestBody(String s) {
        A.checkNotNullParameter(s, "method");
        return !A.areEqual(s, "GET") && !A.areEqual(s, "HEAD");
    }

    public final boolean redirectsToGet(String s) {
        A.checkNotNullParameter(s, "method");
        return !A.areEqual(s, "PROPFIND");
    }

    public final boolean redirectsWithBody(String s) {
        A.checkNotNullParameter(s, "method");
        return A.areEqual(s, "PROPFIND");
    }

    // 去混淆评级： 低(25)
    public static final boolean requiresRequestBody(String s) {
        A.checkNotNullParameter(s, "method");
        return A.areEqual(s, "POST") || A.areEqual(s, "PUT") || A.areEqual(s, "PATCH") || A.areEqual(s, "PROPPATCH") || A.areEqual(s, "REPORT");
    }
}

